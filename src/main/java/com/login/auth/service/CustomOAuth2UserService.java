package com.login.auth.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.login.auth.utils.AuthProvider;

@Service
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

	@Autowired
	private CustomUserDetailService customUserDetailService;

	@Autowired
	private UserService userService;

	private OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();

	@Override
	public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
		OAuth2User oauth2User = delegate.loadUser(userRequest);
		String registrationId = userRequest.getClientRegistration().getRegistrationId();
		Map<String, Object> attributes = oauth2User.getAttributes();

		String email = null;
		String name = null;
		String providerId = null;

		if ("google".equalsIgnoreCase(registrationId)) {
			email = (String) attributes.get("email");
			name = (String) attributes.get("name");
			providerId = (String) attributes.get("sub");
		} else {
			email = (String) attributes.getOrDefault("email", attributes.get("userPrincipalName"));
			name = (String) attributes.getOrDefault("name", attributes.get("displayName"));
			providerId = String.valueOf(attributes.getOrDefault("sub", attributes.get("id")));
		}

		if (email == null) {
			throw new OAuth2AuthenticationException("Email not found from OAuth2 provider");
		}

		AuthProvider provider = AuthProvider.LOCAL;
		if ("google".equalsIgnoreCase(registrationId))
			provider = AuthProvider.GOOGLE;

		userService.createOrUpdateOAuthUser(email, name, provider, providerId);

		return oauth2User;
	}
}
