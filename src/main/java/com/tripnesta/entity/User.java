package com.tripnesta.entity;

import javax.annotation.processing.Generated;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="user")
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	
	@Nonnull
	@Column(name = "username", nullable = false,length = 20)
	private String username;
	
	@Nonnull
	@Column(name="email",nullable = false,length = 30,unique = true)
	private String email;
	
	@Nonnull
	@Column(name="password",nullable = false,length = 20)
	private String password;
	
	@Nonnull
	@Column(name="phone",nullable=false,length=15,unique = true)
	private String phone;
	
	@Nonnull
	@Enumerated(EnumType.STRING)
	private UserRole userrole;
	
	@CreationTimestamp
	@Column(name="created_at",nullable=false,length=50)
	private LocalDateTime created_at;
	
}
