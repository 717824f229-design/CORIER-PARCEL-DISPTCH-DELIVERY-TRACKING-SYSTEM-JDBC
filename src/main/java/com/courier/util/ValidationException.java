package com.courier.util;

public class ValidationException extends Exception {
@Override
public String toString() {
	System.out.println("Enter valid Parcel ID/dates/location!");
	return null;
}
}
