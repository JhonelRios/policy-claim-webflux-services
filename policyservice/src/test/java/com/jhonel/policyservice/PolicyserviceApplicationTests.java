package com.jhonel.policyservice;

import com.jhonel.policyservice.domain.Policy;
import com.jhonel.policyservice.service.PolicyService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.test.StepVerifier;

@SpringBootTest
class PolicyserviceApplicationTests {
	@Autowired
	private PolicyService policyService;

	@Test
	void getById_existing_returnMono() {
		StepVerifier.create(policyService.getById("P-100"))
				.expectNextMatches(p -> p instanceof Policy && p.id().equals("P-100"))
				.verifyComplete();
	}

	@Test
	void getById_missing_completesEmpty() {
		StepVerifier.create(policyService.getById("NONE"))
				.verifyComplete();
	}
}
