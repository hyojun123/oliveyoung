package com.example.service;

import com.example.dto.PromotionDto;

import java.util.List;

/**
 * 프로모션 서비스 인터페이스
 */
public interface PromotionService {

    /**
     * 프로모션 상품 목록 조회
     * @return 프로모션 상품 목록
     */
    List<PromotionDto> selectPromotionList();
}
