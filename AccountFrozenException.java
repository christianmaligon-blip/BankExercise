package samplepackage;

public class AccountFrozenException extends Exception {
	String message = "";
	
	public AccountFrozenException(String message) {
		this.message = message;
	}
	
	public String getMessage() {
		return message;
	}
}
