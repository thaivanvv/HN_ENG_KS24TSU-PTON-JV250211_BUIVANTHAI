package com.ra.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RequestDto {
    @NotBlank(message = "Name can not empty")
    private String buildingName;
    @NotNull(message = "Building area can not empty")
    @Min(value = 1,message = "Area of building have to up 0")
    private double buildingArea;
    @NotBlank(message = "Area Unit can not empty")
    private String areaUnit;
    @NotNull(message = "Start date can not empty")
    private LocalDate startDate;
    @NotNull(message = "time can not empty")
    @Min(value = 1,message = "Time have to up 0")
    private int time;
    @NotBlank(message = "Time unit can not empty")
    private String timeUnit;
    @NotNull(message = "design can not Null")
    private MultipartFile design;
    @NotBlank(message = "content can not empty")
    private String content;
}
