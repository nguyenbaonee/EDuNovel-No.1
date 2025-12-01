package com.example.cart_service.client;

import com.example.cart_service.dto.request.ApiResponse;
import com.example.cart_service.dto.response.CourseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "course-service", url = "http://localhost:8089/api/courses")
public interface CourseFeignClient {

    @GetMapping("/{courseId}")
    CourseResponse getCourse(@PathVariable("courseId") Long courseId);
}