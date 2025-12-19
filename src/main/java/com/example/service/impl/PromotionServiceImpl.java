package com.example.service.impl;

import com.example.dto.PromotionDto;
import com.example.mapper.PromotionMapper;
import com.example.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 프로모션 서비스 구현체
 */
@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {

    private final PromotionMapper promotionMapper;

    /**
     * 프로모션 상품 목록 조회
     * @return 프로모션 상품 목록
     */
    @Override
    public List<PromotionDto> selectPromotionList() {
        return promotionMapper.selectPromotionList();
    }
}
