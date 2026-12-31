package com.chancode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link UserService} 单元测试与边界条件验证。
 */
@DisplayName("UserService 单元测试")
class UserServiceTest {

    private static final DateTimeFormatter BIRTHDAY_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    /**
     * 按指定出生日期拼接 18 位测试身份证号。
     */
    private String buildIdCard(LocalDate birthDate) {
        return "110101" + birthDate.format(BIRTHDAY_FORMATTER) + "1210";
    }

    // ==================== getGender 边界测试 ====================

    @ParameterizedTest
    @ValueSource(strings = {
            "110101200001011210", // 第17位=1（最小奇数）
            "11010120000101129X"  // 第17位=9（最大奇数，末尾带X）
    })
    @DisplayName("getGender：第17位为奇数应返回男")
    void testGetGenderMale(String idCard) {
        assertEquals("男", userService.getGender(idCard));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "110101200001011200", // 第17位=0（最小偶数）
            "11010120000101128X"  // 第17位=8（最大偶数）
    })
    @DisplayName("getGender：第17位为偶数应返回女")
    void testGetGenderFemale(String idCard) {
        assertEquals("女", userService.getGender(idCard));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
            "11010120000101121",   // 17位（长度不足边界）
            "1101012000010112100", // 19位（长度超出边界）
            "1101012000010112A0"   // 第17位非数字
    })
    @DisplayName("getGender：非法身份证号应抛出 IllegalArgumentException")
    void testGetGenderInvalid(String idCard) {
        assertThrows(IllegalArgumentException.class, () -> userService.getGender(idCard));
    }

    // ==================== getAge 边界测试 ====================

    @Test
    @DisplayName("getAge：今天正好满 20 岁（生日当天边界）")
    void testGetAgeExactBirthday() {
        String idCard = buildIdCard(LocalDate.now().minusYears(20));
        assertEquals(20, userService.getAge(idCard));
    }

    @Test
    @DisplayName("getAge：明天才满 20 岁（差1天不满周岁边界）")
    void testGetAgeOneDayBeforeBirthday() {
        String idCard = buildIdCard(LocalDate.now().minusYears(20).plusDays(1));
        assertEquals(19, userService.getAge(idCard));
    }

    @Test
    @DisplayName("getAge：今天刚出生应为 0 岁")
    void testGetAgeNewbornToday() {
        String idCard = buildIdCard(LocalDate.now());
        assertEquals(0, userService.getAge(idCard));
    }

    @Test
    @DisplayName("getAge：未来出生日期应抛出 IllegalArgumentException")
    void testGetAgeFutureBirthday() {
        String idCard = buildIdCard(LocalDate.now().plusDays(1));
        assertThrows(IllegalArgumentException.class, () -> userService.getAge(idCard));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
            "11010120000101121",   // 17位（长度不足边界）
            "1101012000010112100", // 19位（长度超出边界）
            "1101012000AB011210"   // 出生日期含非数字字符
    })
    @DisplayName("getAge：非法身份证号或无效出生日期应抛出 IllegalArgumentException")
    void testGetAgeInvalid(String idCard) {
        assertThrows(IllegalArgumentException.class, () -> userService.getAge(idCard));
    }
}
