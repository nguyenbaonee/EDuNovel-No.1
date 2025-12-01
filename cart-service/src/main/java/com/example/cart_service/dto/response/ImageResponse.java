package com.example.cart_service.dto.response;

import com.example.cart_service.enums.ImageType;
import com.example.cart_service.enums.ObjectType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImageResponse {
    Long id;
    ObjectType objectType;

    Long objectId;

    String url;

    ImageType type;
    boolean isPrimary;
    String fileName;
}
