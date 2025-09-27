package com.insurence.dto;

import java.util.ArrayList;
import java.util.List;

import com.insurence.entity.Services;
import com.insurence.entity.VehicalType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PolicyResponseDto {
	
	private Long policyId;
	private String policyName;
	private Double policyAmount;
	private String description;
	private VehicalType vehicleType;
	private List<Services> services = new ArrayList<>();
	

}
