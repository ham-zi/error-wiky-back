package com.errorwiky.test;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.errorwiky.auth.UserResponse;
import com.errorwiky.user.UserEntity;
import com.errorwiky.user.UserRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    public UserResponse findUser(Long userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자가 존재하지 않습니다."));

        return UserResponse.from(user);
    }

    @Transactional
    public void changeName(Long userId, String name) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자가 존재하지 않습니다."));

        user.changeName(name);
    }
}