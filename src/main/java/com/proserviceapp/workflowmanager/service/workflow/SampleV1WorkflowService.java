package com.proserviceapp.workflowmanager.service.workflow;

import org.springframework.stereotype.Component;

@Component
public class SampleV1WorkflowService {

	public String greet(String name) {
		return "Hello " + name;
	}

}
