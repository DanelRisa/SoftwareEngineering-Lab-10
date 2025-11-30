package lab10.lab10.services;

import lab10.lab10.dto.CountryDto;
import lab10.lab10.dto.ItemDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Random;

@SpringBootTest
class ItemServiceTest {

    @Autowired
    private ItemService itemService;

    @Autowired
    private CountryService countryService;

    @Test
    void getAllItemsTest() {
        List<ItemDto> items = itemService.getAllItems();

        Assertions.assertNotNull(items);

        Assertions.assertNotEquals(0, items.size());

        for (ItemDto item : items) {
            Assertions.assertNotNull(item);
            Assertions.assertNotNull(item.getId());
            Assertions.assertNotNull(item.getName());
            Assertions.assertNotNull(item.getPrice());
            Assertions.assertNotNull(item.getQuantity());
            Assertions.assertNotNull(item.getManufacturer());
            Assertions.assertNotNull(item.getManufacturer().getId());
        }
    }

    @Test
    void getItemByIdTest() {
        List<ItemDto> items = itemService.getAllItems();
        Assertions.assertFalse(items.isEmpty());

        Random random = new Random();
        int randomIndex = random.nextInt(items.size());
        Long existingItemId = items.get(randomIndex).getId();

        ItemDto item = itemService.getItemById(existingItemId);

        Assertions.assertNotNull(item);
        Assertions.assertEquals(existingItemId, item.getId());
        Assertions.assertNotNull(item.getName());
        Assertions.assertNotNull(item.getPrice());
        Assertions.assertNotNull(item.getQuantity());
        Assertions.assertNotNull(item.getManufacturer());

        ItemDto nonExistentItem = itemService.getItemById(-1L);
        Assertions.assertNull(nonExistentItem);
    }

    @Test
    void createItemTest() {
        List<CountryDto> countries = countryService.getAllCountries();
        Assertions.assertFalse(countries.isEmpty());
        CountryDto manufacturer = countries.get(0);

        ItemDto newItem = ItemDto.builder()
                .name("New Test Product")
                .price(499)
                .quantity(25)
                .manufacturer(manufacturer)
                .build();

        ItemDto createdItem = itemService.createItem(newItem);

        Assertions.assertNotNull(createdItem);
        Assertions.assertNotNull(createdItem.getId());
        Assertions.assertEquals(newItem.getName(), createdItem.getName());
        Assertions.assertEquals(newItem.getPrice(), createdItem.getPrice());
        Assertions.assertEquals(newItem.getQuantity(), createdItem.getQuantity());
        Assertions.assertEquals(newItem.getManufacturer().getId(), createdItem.getManufacturer().getId());

        ItemDto retrievedItem = itemService.getItemById(createdItem.getId());
        Assertions.assertNotNull(retrievedItem);
        Assertions.assertEquals(createdItem.getId(), retrievedItem.getId());
        Assertions.assertEquals(createdItem.getName(), retrievedItem.getName());
    }

    @Test
    void updateItemTest() {
        List<ItemDto> items = itemService.getAllItems();
        Assertions.assertFalse(items.isEmpty());

        ItemDto existingItem = items.get(0);
        Long itemId = existingItem.getId();

        List<CountryDto> countries = countryService.getAllCountries();
        Assertions.assertTrue(countries.size() > 1);
        CountryDto newManufacturer = countries.get(1);

        ItemDto updatedData = ItemDto.builder()
                .name("Updated Product Name")
                .price(599)
                .quantity(40)
                .manufacturer(newManufacturer)
                .build();

        ItemDto updatedItem = itemService.updateItem(itemId, updatedData);

        Assertions.assertNotNull(updatedItem);
        Assertions.assertEquals(itemId, updatedItem.getId());
        Assertions.assertEquals(updatedData.getName(), updatedItem.getName());
        Assertions.assertEquals(updatedData.getPrice(), updatedItem.getPrice());
        Assertions.assertEquals(updatedData.getQuantity(), updatedItem.getQuantity());
        Assertions.assertEquals(updatedData.getManufacturer().getId(), updatedItem.getManufacturer().getId());

        ItemDto retrievedItem = itemService.getItemById(itemId);
        Assertions.assertNotNull(retrievedItem);
        Assertions.assertEquals(updatedData.getName(), retrievedItem.getName());
        Assertions.assertEquals(updatedData.getManufacturer().getId(), retrievedItem.getManufacturer().getId());

        ItemDto nonExistentUpdate = itemService.updateItem(-1L, updatedData);
        Assertions.assertNull(nonExistentUpdate);
    }

    @Test
    void deleteItemTest() {
        List<CountryDto> countries = countryService.getAllCountries();
        Assertions.assertFalse(countries.isEmpty());
        CountryDto manufacturer = countries.get(0);

        ItemDto newItem = ItemDto.builder()
                .name("Test Item for Delete")
                .price(199)
                .quantity(10)
                .manufacturer(manufacturer)
                .build();

        ItemDto createdItem = itemService.createItem(newItem);
        Long itemId = createdItem.getId();

        Assertions.assertNotNull(itemService.getItemById(itemId));

        boolean deleteResult = itemService.deleteItem(itemId);
        Assertions.assertTrue(deleteResult);

        ItemDto deletedItem = itemService.getItemById(itemId);
        Assertions.assertNull(deletedItem);

        boolean nonExistentDelete = itemService.deleteItem(-1L);
        Assertions.assertFalse(nonExistentDelete);
    }

    @Test
    void getItemsByManufacturerTest() {
        List<CountryDto> countries = countryService.getAllCountries();
        Assertions.assertFalse(countries.isEmpty());

        CountryDto manufacturer = countries.get(0);
        Long manufacturerId = manufacturer.getId();

        List<ItemDto> itemsByManufacturer = itemService.getItemsByManufacturer(manufacturerId);

        Assertions.assertNotNull(itemsByManufacturer);

        for (ItemDto item : itemsByManufacturer) {
            Assertions.assertNotNull(item);
            Assertions.assertEquals(manufacturerId, item.getManufacturer().getId());
        }

        List<ItemDto> nonExistentManufacturerItems = itemService.getItemsByManufacturer(-1L);
        Assertions.assertNotNull(nonExistentManufacturerItems);
        Assertions.assertTrue(nonExistentManufacturerItems.isEmpty());
    }

    @Test
    void manyToOneRelationshipTest() {

        List<ItemDto> allItems = itemService.getAllItems();
        Assertions.assertFalse(allItems.isEmpty());

        for (ItemDto item : allItems) {
            Assertions.assertNotNull(item.getManufacturer());
            Assertions.assertNotNull(item.getManufacturer().getId());
            Assertions.assertNotNull(item.getManufacturer().getName());
            Assertions.assertNotNull(item.getManufacturer().getCode());

            CountryDto manufacturer = countryService.getCountryById(item.getManufacturer().getId());
            Assertions.assertNotNull(manufacturer);
            Assertions.assertEquals(item.getManufacturer().getId(), manufacturer.getId());
        }
    }
}