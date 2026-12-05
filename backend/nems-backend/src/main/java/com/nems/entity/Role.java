package com.nems.entity;

import com.nems.entity.enums.RoleName;

import jakarta.persistence.*;

@Entity
@Table(name="roles")
public class Role {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false, unique = true)
	private RoleName roleName;
	
	public Long getId() {
        return id;
    }

    public RoleName getRoleName() {
        return roleName;
    }

    public void setRoleName(RoleName roleName) {
        this.roleName = roleName;
    }
	
}
