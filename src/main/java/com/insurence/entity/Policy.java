package com.insurence.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "POLICY")
@Data
@ToString(exclude = "services")
@EqualsAndHashCode(exclude = "services")
@AllArgsConstructor
@NoArgsConstructor
public class Policy {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long policyId;
	private String policyName;
	private Double policyAmt;
	private String description;
	
//	@Enumerated(EnumType.STRING)
	private VehicalType vehichleType;
	
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
			name = "Policy_Services",
			joinColumns = @JoinColumn(name = "policy_id"),
			inverseJoinColumns = @JoinColumn(name = "service_id")
		)
	@JsonIgnoreProperties({"policies"}) 
	private List<Services> services = new ArrayList<>();

}
