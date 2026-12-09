package com.docmind.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"jwt.secret=VGhpcy1pcy1hLXRlc3Qtb25seS1qd3Qtc2VjcmV0LWtleS0xMjM0NTY=",
		"spring.datasource.password=test-only-password"
})
class BackendApplicationTests {

	@Test
	void contextLoads() {
	}

}
