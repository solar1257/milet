package com.example.milet.util;

import org.springframework.jdbc.support.JdbcUtils;
import java.util.HashMap;

/**
 * 데이터베이스의 스네이크 케이스 컬럼명을 자동으로 카멜 케이스로 변환하는 커스텀 Map 클래스입니다.
 * MyBatis의 resultType으로 이 클래스를 사용하면 별도의 설정 없이 자동 변환이 가능합니다.
 */
public class miletMap extends HashMap<String, Object> {

    private static final long serialVersionUID = 1L;

    /**
     * Map에 값을 저장할 때, 키(Key)를 카멜 케이스로 변환합니다.
     * 예: "FULL_NAME" -> "fullName"
     * @param key 데이터베이스의 컬럼명 (스네이크 케이스)
     * @param value 해당 컬럼의 값
     * @return 기존 키에 매핑되어 있던 값 (없으면 null)
     */
    @Override
    public Object put(String key, Object value) {
        // JdbcUtils.convertUnderscoreNameToPropertyName()을 사용하여 키를 카멜케이스로 변환합니다.
        // 이 유틸리티는 spring-jdbc 라이브러리에 포함되어 있습니다.
        return super.put(JdbcUtils.convertUnderscoreNameToPropertyName(key), value);
    }
}