package com.example.demo;

/**
 * packageName    : com.example.demo
 * fileName       : UserUpdateRequestDto
 * author         : choisujin
 * date           : 2025. 9. 21.
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025. 9. 21.        choisujin       최초 생성
 */
public class UserUpdateRequestDto {
    private String name;
    private Long age;
    private boolean isActive;

    public String getName() {
        return name;
    }

    public Long getAge() {
        return age;
    }

    public boolean getIsActive() {
        return isActive;
    }
}
