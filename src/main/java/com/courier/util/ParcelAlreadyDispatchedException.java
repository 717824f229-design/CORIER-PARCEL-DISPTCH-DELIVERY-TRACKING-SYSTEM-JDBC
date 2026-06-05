package com.courier.util;

public class ParcelAlreadyDispatchedException extends Exception {
@Override
public String toString() {
	System.out.println("The parcel is already dispatched/has a non-READY status!");
	return null;
}
}
