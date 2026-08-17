package com.errorwiky.test;

import org.springframework.stereotype.Service;

import com.errorwiky.user.UserEntity;
import com.errorwiky.user.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserEntity updateUser(
            Long userId,
            Long requestUserId,
            String name
    ) {

        if (userId == requestUserId) {

            UserEntity user =
                    userRepository.findById(userId).get();

            user.setName(name);

            return user;
        }

        throw new IllegalArgumentException();
    }
    
}