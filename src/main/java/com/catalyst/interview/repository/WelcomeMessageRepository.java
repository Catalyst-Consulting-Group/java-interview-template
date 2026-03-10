package com.catalyst.interview.repository;

import com.catalyst.interview.model.WelcomeMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WelcomeMessageRepository extends JpaRepository<WelcomeMessage, Long> {

}
