package com.chancode;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * 用户信息解析服务，基于 18 位中国大陆居民身份证号提取年龄与性别。
 */
public class UserService {

    private static final int ID_CARD_LENGTH = 18;
    private static final DateTimeFormatter BIRTHDAY_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * 根据 18 位身份证号计算周岁年龄。
     *
     * @param idCard 18 位居民身份证号
     * @return 周岁年龄
     * @throws IllegalArgumentException 当身份证号为空、长度非 18 位、出生日期无效或晚于当前日期时抛出
     */
    public Integer getAge(String idCard) {
        validateLength(idCard);
        LocalDate birthDate;
        try {
            birthDate = LocalDate.parse(idCard.substring(6, 14), BIRTHDAY_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("无效的出生日期", e);
        }

        LocalDate today = LocalDate.now();
        if (birthDate.isAfter(today)) {
            throw new IllegalArgumentException("出生日期不能晚于当前日期");
        }
        return Period.between(birthDate, today).getYears();
    }

    /**
     * 根据 18 位身份证号判断性别（第 17 位奇数为男，偶数为女）。
     *
     * @param idCard 18 位居民身份证号
     * @return {@code "男"} 或 {@code "女"}
     * @throws IllegalArgumentException 当身份证号为空、长度非 18 位或第 17 位非数字时抛出
     */
    public String getGender(String idCard) {
        validateLength(idCard);
        int genderNum = Integer.parseInt(idCard.substring(16, 17));
        return genderNum % 2 == 1 ? "男" : "女";
    }

    private void validateLength(String idCard) {
        if (idCard == null || idCard.length() != ID_CARD_LENGTH) {
            throw new IllegalArgumentException("无效的身份证号码");
        }
    }
}
