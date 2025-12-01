package com.example.cart_service.dto.response;

import com.example.cart_service.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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

    Long price;
}
