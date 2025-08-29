package com.moira.service;

import com.moira.entity.AuthProvider;
import com.moira.entity.User;
import com.moira.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        Optional<User> userOptional = userRepository.findByEmail(email);
        User user;

        if (userOptional.isPresent()) {
            user = userOptional.get();
            // Update user's name if it has changed
            String name = oAuth2User.getAttribute("name");
            if (name != null && !name.isEmpty()) {
                String[] names = name.split(" ");
                user.setFirstName(names[0]);
                if (names.length > 1) {
                    user.setLastName(names[1]);
                }
            }
        } else {
            // Create a new user
            user = new User();
            user.setEmail(email);
            String name = oAuth2User.getAttribute("name");
            if (name != null && !name.isEmpty()) {
                String[] names = name.split(" ");
                user.setFirstName(names[0]);
                if (names.length > 1) {
                    user.setLastName(names[names.length - 1]);
                }
            }
            user.setProvider(
                    AuthProvider.valueOf(userRequest.getClientRegistration().getRegistrationId().toUpperCase()));
            user.setProviderId(oAuth2User.getName());
        }

        userRepository.save(user);
        return oAuth2User;
    }
}
