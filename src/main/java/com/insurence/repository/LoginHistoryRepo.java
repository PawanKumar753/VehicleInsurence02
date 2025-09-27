package com.insurence.repository;

import java.time.LocalDate;

import org.hibernate.annotations.processing.SQL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.insurence.entity.LoginHistory;

public interface LoginHistoryRepo extends JpaRepository<LoginHistory, Long> {
	
	@Query("SELECT COUNT(ul) FROM LoginHistory ul WHERE ul.email=:email AND ul.loggedDate =:currentDate")
	Long logCount(@Param("email") String userId, @Param("currentDate") LocalDate currentDate);

}
