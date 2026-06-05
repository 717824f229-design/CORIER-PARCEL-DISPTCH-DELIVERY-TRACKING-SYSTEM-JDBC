package com.courier.app;
import com.courier.dao.DispatchDAO;
import java.util.Scanner;
import com.courier.service.DispatchService;
import java.sql.Date;
import java.sql.Timestamp;

public class CourierMain {
	private static DispatchService dispatchService;

	public static void main(String[] args) {
		dispatchService = new DispatchService();
		Scanner sc = new Scanner(System.in);
		System.out.println("--- Courier Dispatch Console ---");
		// TEST 1: Attempt to dispatch a parcel already dispatched
		try {
			boolean r = dispatchService.dispatchParcel("PCL2025002", "VH1005", new Date(0),
					new Date(System.currentTimeMillis() + 3 * 24 * 3600 * 1000L));
			System.out.println(r ? "DISPATCHED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}
		// TEST 2: Successful dispatch
		try {
			boolean r = dispatchService.dispatchParcel("PCL2025001", "VH1008", new Date(0),
					new Date(System.currentTimeMillis() + 2 * 24 * 3600 * 1000L));
			System.out.println(r ? "DISPATCHED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}
		// TEST 3: Record delivery status (out for delivery)
		try {
			boolean r = dispatchService.recordDeliveryStatus(90001, "Bengaluru -Local", "OUT_FOR_DELIVERY",
					new Timestamp(System.currentTimeMillis()));
			System.out.println(r ? "STATUS RECORDED" : "FAILED");
		} catch (Exception e) {
			System.out.println(e);
		}
		sc.close();
	}
}