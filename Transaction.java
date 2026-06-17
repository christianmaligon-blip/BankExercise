package samplepackage;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
	private String type;
	private double amount;
	private LocalDateTime time_stamp;
	private String datetime = "";

	public Transaction(String type, double amount) {
		this.type = type;
		this.amount = amount;
		this.time_stamp = LocalDateTime.now();
		this.datetime = time_stamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
	}
	
	public double getAmount() {
		return amount;
	}

	public String toString() {
		return String.format("type = %s, amount = %.3f, time_stamp = %s\n", type, amount, datetime);
	}
}
