package com.autoverse.autoverse_api.user.application;

import com.autoverse.autoverse_api.user.infrastructure.UserJpaRepositoryImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserJpaRepositoryImpl userJpaRepositoryImpl;
}
