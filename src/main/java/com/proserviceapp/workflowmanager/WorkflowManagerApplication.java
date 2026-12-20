package com.proserviceapp.workflowmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = { "org.kie.kogito.**", "com.proserviceapp.workflowmanager.**" })
public class WorkflowManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkflowManagerApplication.class, args);
	}

}
