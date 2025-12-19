package com.example.controller;

import com.example.dto.ApiResponse;
import com.example.dto.PromotionDto;
import com.example.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 프로모션 컨트롤러
 */
@RestController
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    /**
     * 프로모션 상품 목록 조회
     * @return 프로모션 상품 목록
     */
    @GetMapping("/api/v1/promotions")
    public ApiResponse<List<PromotionDto>> selectPromotionList() {
        List<PromotionDto> list = promotionService.selectPromotionList();
        return ApiResponse.success(list);
    }
}
