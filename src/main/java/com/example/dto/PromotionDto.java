package com.example.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * 프로모션 DTO
 */
@Getter
@Setter
public class PromotionDto {

    /** 상품코드 */
    private String prodCd;

    /** 상품명 */
    private String prodNm;

    /** 프로모션 가격 */
    private Integer promoPrice;

    /** 시작일자 */
    private String startDt;

    /** 종료일자 */
    private String endDt;
}
