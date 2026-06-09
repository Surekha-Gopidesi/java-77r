package com.collections;

public class SupportRequest {
	int requestId;
	String employeeName;
	String issue;
	public SupportRequest(int requestId, String employeeName, String issue) {
		super();
		this.requestId = requestId;
		this.employeeName = employeeName;
		this.issue = issue;
	}
	public int getRequestId() {
		return requestId;
	}
	public void setRequestId(int requestId) {
		this.requestId = requestId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getIssue() {
		return issue;
	}
	public void setIssue(String issue) {
		this.issue = issue;
	}
	@Override
	public String toString() {
		return "SupportRequest [requestId=" + requestId + ", employeeName=" + employeeName + ", issue=" + issue + "]";
	}
	

}
