package lab10.lab10.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class CountryDto {
    private Long id;
    private String name;
    private String code;
}