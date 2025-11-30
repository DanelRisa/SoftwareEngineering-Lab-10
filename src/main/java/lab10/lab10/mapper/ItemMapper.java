package lab10.lab10.mapper;

import lab10.lab10.dto.ItemDto;
import lab10.lab10.models.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring", uses = CountryMapper.class)
public interface ItemMapper {

    @Mapping(source = "manufacturer", target = "manufacturer")
    ItemDto toDto(Item item);

    @Mapping(source = "manufacturer", target = "manufacturer")
    Item toEntity(ItemDto itemDto);

    List<ItemDto> toDtoList(List<Item> items);
    List<Item> toEntityList(List<ItemDto> itemDtos);
}