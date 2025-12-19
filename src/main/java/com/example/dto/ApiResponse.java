package com.example.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * 공통 API 응답 DTO
 */
@Getter
@Setter
public class ApiResponse<T> {

    /** 결과 코드 */
    private String resultCode;

    /** 결과 메시지 */
    private String resultMsg;

    /** 응답 데이터 */
    private T data;

    /**
     * 성공 응답 생성
     * @param data 응답 데이터
     * @return 성공 응답
     */
    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setResultCode("200");
        response.setResultMsg("성공");
        response.setData(data);
        return response;
    }

    /**
     * 실패 응답 생성
     * @param resultCode 결과 코드
     * @param resultMsg 결과 메시지
     * @return 실패 응답
     */
    public static <T> ApiResponse<T> fail(String resultCode, String resultMsg) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setResultCode(resultCode);
        response.setResultMsg(resultMsg);
        response.setData(null);
        return response;
    }
}
