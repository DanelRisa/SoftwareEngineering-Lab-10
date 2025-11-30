package lab10.lab10.services;

import lab10.lab10.dto.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAllItems();
    ItemDto getItemById(Long id);
    ItemDto createItem(ItemDto itemDto);
    ItemDto updateItem(Long id, ItemDto itemDto);
    boolean deleteItem(Long id);
    List<ItemDto> getItemsByManufacturer(Long manufacturerId);
}
