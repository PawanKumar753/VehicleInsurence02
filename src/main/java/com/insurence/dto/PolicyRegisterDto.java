package com.insurence.dto;

import java.util.HashSet;
import java.util.Set;

import com.insurence.entity.Services;
import com.insurence.entity.VehicalType;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PolicyRegisterDto {
	
	private String policyName;
	private Double policyAmount;
	private String description;
	private VehicalType vehichleType;
	
	private Set<Long> services = new HashSet<>();

}
