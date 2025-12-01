package com.example.LMS.dto.Response;

import com.example.LMS.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse {

    Long id;

    String name;

    String code;

    List<ImageResponse> thumbnail;

    String description;
    Status status;

    String author;

    BigDecimal price;
    String descriptionDetail;
}
