package lab10.lab10.mapper;


import lab10.lab10.dto.CountryDto;
import lab10.lab10.dto.ItemDto;
import lab10.lab10.models.Country;
import lab10.lab10.models.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class ItemMapperTest {

    @Autowired
    private ItemMapper itemMapper;

    @Test
    void convertEntityToDtoTest() {
        Country country = new Country();
        country.setId(1L);
        country.setName("United States");
        country.setCode("US");

        Item item = new Item();
        item.setId(1L);
        item.setName("iPhone 15");
        item.setPrice(999);
        item.setQuantity(50);
        item.setManufacturer(country);

        ItemDto itemDto = itemMapper.toDto(item);

        Assertions.assertNotNull(itemDto);

        Assertions.assertNotNull(itemDto.getId());
        Assertions.assertNotNull(itemDto.getName());
        Assertions.assertNotNull(itemDto.getPrice());
        Assertions.assertNotNull(itemDto.getQuantity());
        Assertions.assertNotNull(itemDto.getManufacturer());

        Assertions.assertEquals(item.getId(), itemDto.getId());
        Assertions.assertEquals(item.getName(), itemDto.getName());
        Assertions.assertEquals(item.getPrice(), itemDto.getPrice());
        Assertions.assertEquals(item.getQuantity(), itemDto.getQuantity());
        Assertions.assertEquals(item.getManufacturer().getId(), itemDto.getManufacturer().getId());
    }

    @Test
    void convertDtoToEntityTest() {
        CountryDto countryDto = CountryDto.builder()
                .id(1L)
                .name("Kazakhstan")
                .code("KZ")
                .build();

        ItemDto itemDto = ItemDto.builder()
                .id(1L)
                .name("Xiaomi Pad 7 Pro")
                .price(2922229)
                .quantity(122250)
                .manufacturer(countryDto)
                .build();

        Item item = itemMapper.toEntity(itemDto);

        Assertions.assertNotNull(item);

        Assertions.assertNotNull(item.getId());
        Assertions.assertNotNull(item.getName());
        Assertions.assertNotNull(item.getPrice());
        Assertions.assertNotNull(item.getQuantity());
        Assertions.assertNotNull(item.getManufacturer());

        Assertions.assertEquals(itemDto.getId(), item.getId());
        Assertions.assertEquals(itemDto.getName(), item.getName());
        Assertions.assertEquals(itemDto.getPrice(), item.getPrice());
        Assertions.assertEquals(itemDto.getQuantity(), item.getQuantity());
        Assertions.assertEquals(itemDto.getManufacturer().getId(), item.getManufacturer().getId());
    }

    @Test
    void convertEntityListToDtoListTest() {
        Country country = new Country();
        country.setId(1L);
        country.setName("United States");
        country.setCode("US");

        List<Item> items = new ArrayList<>();

        Item item1 = new Item();
        item1.setId(1L);
        item1.setName("iPhone 15");
        item1.setPrice(999);
        item1.setQuantity(50);
        item1.setManufacturer(country);
        items.add(item1);

        Item item2 = new Item();
        item2.setId(2L);
        item2.setName("MacBook Pro");
        item2.setPrice(1999);
        item2.setQuantity(30);
        item2.setManufacturer(country);
        items.add(item2);

        List<ItemDto> itemDtos = itemMapper.toDtoList(items);

        Assertions.assertNotNull(itemDtos);

        Assertions.assertEquals(items.size(), itemDtos.size());

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            ItemDto itemDto = itemDtos.get(i);

            Assertions.assertNotNull(itemDto);
            Assertions.assertEquals(item.getId(), itemDto.getId());
            Assertions.assertEquals(item.getName(), itemDto.getName());
            Assertions.assertEquals(item.getPrice(), itemDto.getPrice());
            Assertions.assertEquals(item.getQuantity(), itemDto.getQuantity());
            Assertions.assertEquals(item.getManufacturer().getId(), itemDto.getManufacturer().getId());
        }
    }
}