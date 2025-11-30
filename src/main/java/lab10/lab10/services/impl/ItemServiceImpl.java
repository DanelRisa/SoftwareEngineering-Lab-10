package lab10.lab10.services.impl;

import lab10.lab10.dto.ItemDto;
import lab10.lab10.mapper.ItemMapper;
import lab10.lab10.models.Country;
import lab10.lab10.models.Item;
import lab10.lab10.repositories.CountryRepository;
import lab10.lab10.repositories.ItemRepository;
import lab10.lab10.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CountryRepository countryRepository;
    private final ItemMapper itemMapper;

    @Override
    public List<ItemDto> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return itemMapper.toDtoList(items);
    }

    @Override
    public ItemDto getItemById(Long id) {
        Item item = itemRepository.findById(id).orElse(null);
        if (Objects.isNull(item)) {
            return null;
        }
        return itemMapper.toDto(item);
    }

    @Override
    public ItemDto createItem(ItemDto itemDto) {
        // Проверяем существование страны-производителя
        Country manufacturer = countryRepository.findById(
                itemDto.getManufacturer().getId()
        ).orElse(null);

        if (Objects.isNull(manufacturer)) {
            return null;
        }

        Item item = itemMapper.toEntity(itemDto);
        item.setManufacturer(manufacturer);

        Item savedItem = itemRepository.save(item);
        return itemMapper.toDto(savedItem);
    }

    @Override
    public ItemDto updateItem(Long id, ItemDto itemDto) {
        Item existingItem = itemRepository.findById(id).orElse(null);
        if (Objects.isNull(existingItem)) {
            return null;
        }

        // Проверяем существование новой страны-производителя
        Country manufacturer = countryRepository.findById(
                itemDto.getManufacturer().getId()
        ).orElse(null);

        if (Objects.isNull(manufacturer)) {
            return null;
        }

        existingItem.setName(itemDto.getName());
        existingItem.setPrice(itemDto.getPrice());
        existingItem.setQuantity(itemDto.getQuantity());
        existingItem.setManufacturer(manufacturer);

        Item updatedItem = itemRepository.save(existingItem);
        return itemMapper.toDto(updatedItem);
    }

    @Override
    public boolean deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            return false;
        }
        itemRepository.deleteById(id);
        return true;
    }

    @Override
    public List<ItemDto> getItemsByManufacturer(Long manufacturerId) {
        Country manufacturer = countryRepository.findById(manufacturerId).orElse(null);
        if (Objects.isNull(manufacturer)) {
            return List.of();
        }

        List<Item> items = itemRepository.findByManufacturer(manufacturer);
        return itemMapper.toDtoList(items);
    }
}