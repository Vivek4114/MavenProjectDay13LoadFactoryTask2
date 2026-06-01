package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("library")
public class Library {

	@Value("${library.name}")
	String name;

	@Value("${library.location}")
	String location;

	@Value("${library.maxBooks}")
	int maxBooks;

	@Value("${library.openingHours}")
	String openingHours;

	@Value("${library.closedOn}")
	String closedOn;

	@Value("${library.contactEmail}")
	String contactEmail;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getMaxBooks() {
		return maxBooks;
	}

	public void setMaxBooks(int maxBooks) {
		this.maxBooks = maxBooks;
	}

	public String getOpeningHours() {
		return openingHours;
	}

	public void setOpeningHours(String openingHours) {
		this.openingHours = openingHours;
	}

	public String getClosedOn() {
		return closedOn;
	}

	public void setClosedOn(String closedOn) {
		this.closedOn = closedOn;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public void displayLibraryInfo() {
		System.out.println("Library [name=" + name + ", location=" + location + ", maxBooks=" + maxBooks
				+ ", openingHours=" + openingHours + ", closedOn=" + closedOn + ", contactEmail=" + contactEmail);
	}

}
