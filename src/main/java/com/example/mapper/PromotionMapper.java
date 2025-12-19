package com.example.mapper;

import com.example.dto.PromotionDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 프로모션 매퍼 인터페이스
 */
@Mapper
public interface PromotionMapper {

    /**
     * 프로모션 상품 목록 조회
     * @return 프로모션 상품 목록
     */
    List<PromotionDto> selectPromotionList();
}
