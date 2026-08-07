package in.rinky.expensewise.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.rinky.expensewise.entity.ProfileEntity;

public interface ProfileRepository extends JpaRepository<ProfileEntity, Long>{
	
	//select * from tbl_profiles where email = ?
	Optional<ProfileEntity> findByEmail(String email);
	
	//joa will execute 
	//select * from tbl_profiles where activation_tocken = ?
	Optional<ProfileEntity> findByActivationToken(String activationToken);
}
