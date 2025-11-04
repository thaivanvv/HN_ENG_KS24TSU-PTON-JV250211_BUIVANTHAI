package com.ra.model.dto.response;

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
public class ResponseDto {
    private String buildingName;
    private double buildingArea;
    private String areaUnit;
    private LocalDate startDate;
    private int time;
    private String timeUnit;
    private String design;
    private String content;
    public String status;

    public void setStatus(int statusNumber){
        switch (statusNumber){
            case 1:
                this.status = "progressing";
                break;
            case 2:
                this.status = "Done";
                break;
            case 0:
                this.status = "Canceled";
                break;
            default:
                this.status = "Error";
                break;
        }
    }
}
