package com.nems.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nems.entity.AppUser;
import com.nems.entity.enums.RoleName;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

	Optional<AppUser> findByUsername(String name);
	boolean existsByUsername(String name);

    // Fetch users along with their roles
    @EntityGraph(attributePaths = "roles")
    @Query("SELECT u FROM AppUser u")
    List<AppUser> findAllWithRoles();

    // Fetch a specific user along with roles
    @EntityGraph(attributePaths = "roles")
    @Query("SELECT u FROM AppUser u WHERE u.id = :id")
    Optional<AppUser> findWithRolesById(Long id);
    
    @Query("""
    	    SELECT COUNT(DISTINCT u)
    	    FROM AppUser u JOIN u.roles r
    	    WHERE r.roleName = :roleName
    	      AND u.enabled = true
    	    """)
    	long countEnabledUsersWithRole(
    	        @org.springframework.data.repository.query.Param("roleName")RoleName roleName);
	
}
