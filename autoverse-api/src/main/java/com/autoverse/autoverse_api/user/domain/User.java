package com.autoverse.autoverse_api.user.domain;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class User {
    private final Long id;                 // 신규 생성 시 null
    private final String username;
    private final String displayName;
    private final String avatarUrl;
    private final LocalDateTime createdAt;

    /** 신규 유저 팩토리 */
    public static User createNew(String username, String displayName, String avatarUrl) {
        return User.builder()
                .id(null)
                .username(username)
                .displayName(displayName)
                .avatarUrl(avatarUrl)
                .createdAt(LocalDateTime.now())
                .build();
    }

    /** 기존 유저 복원 팩토리 */
    public static User ofExisting(Long id, String username, String displayName, String avatarUrl, LocalDateTime createdAt) {
        return User.builder()
                .id(id)
                .username(username)
                .displayName(displayName)
                .avatarUrl(avatarUrl)
                .createdAt(createdAt)
                .build();
    }

    /** 이름 변경 */
    public User rename(String newDisplayName) {
        return this.toBuilder().displayName(newDisplayName).build();
    }

    /** 아바타 변경 */
    public User changeAvatar(String newAvatarUrl) {
        return this.toBuilder().avatarUrl(newAvatarUrl).build();
    }

    /** toBuilder로 복사 기반 수정 가능 */
    public User.UserBuilder toBuilder() {
        return User.builder()
                .id(this.id)
                .username(this.username)
                .displayName(this.displayName)
                .avatarUrl(this.avatarUrl)
                .createdAt(this.createdAt);
    }
}
