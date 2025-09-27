package com.insurence.dto;

import com.insurence.entity.ServiceType;
import com.insurence.entity.VehicalType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateService {
	
	private Long id;
	private Long policyId;
	private String serviceName;
	private VehicalType vehicleType;
	
	private ServiceType serviceType;
	private String discription;
	private Long dureation;
	private Double price;
	private String status;
}
