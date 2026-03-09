package com.catalyst.midlevel.repository;

import com.catalyst.midlevel.model.WelcomeMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WelcomeMessageRepository extends JpaRepository<WelcomeMessage, Long> {

}
