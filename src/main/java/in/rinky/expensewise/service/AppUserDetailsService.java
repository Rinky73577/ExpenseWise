package in.rinky.expensewise.service;

import java.util.Collections;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.rinky.expensewise.entity.ProfileEntity;
import in.rinky.expensewise.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {
	private final ProfileRepository profileRepository;
	@Override 
	//this mtd is responsible for loading the pf from the db - it will find the pf based on tge  emailadd
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		ProfileEntity existingProfile = profileRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Profile not found with email: " + email));
		return User.builder()
				.username(existingProfile.getEmail())
				.password(existingProfile.getPassword())
				.authorities(Collections.emptyList())
				.build();
	}
	
}
