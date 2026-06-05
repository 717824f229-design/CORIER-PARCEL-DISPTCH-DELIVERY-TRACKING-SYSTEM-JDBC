package com.courier.bean;
import java.sql.Date;
public class Dispatch {
	private int dispatchID;
	private String parcelID;
	private String vehicleID;
	private Date dispatchedDate;
	private Date expectedDeliveryDate;
	private String status;
	public Dispatch() {}
	public Dispatch(int dispatchID, String parcelID, String vehicleID, Date dispatchedDate, Date expectedDeliveryDate,
			String status) {
		
		this.dispatchID = dispatchID;
		this.parcelID = parcelID;
		this.vehicleID = vehicleID;
		this.dispatchedDate = dispatchedDate;
		this.expectedDeliveryDate = expectedDeliveryDate;
		this.status = status;
	}
	public int getDispatchID() {
		return dispatchID;
	}
	public void setDispatchID(int dispatchID) {
		this.dispatchID = dispatchID;
	}
	public String getParcelID() {
		return parcelID;
	}
	public void setParcelID(String parcelID) {
		this.parcelID = parcelID;
	}
	public String getVehicleID() {
		return vehicleID;
	}
	public void setVehicleID(String vehicleID) {
		this.vehicleID = vehicleID;
	}
	public Date getDispatchedDate() {
		return dispatchedDate;
	}
	public void setDispatchedDate(Date dispatchedDate) {
		this.dispatchedDate = dispatchedDate;
	}
	public Date getExpectedDeliveryDate() {
		return expectedDeliveryDate;
	}
	public void setExpectedDeliveryDate(Date expectedDeliveryDate) {
		this.expectedDeliveryDate = expectedDeliveryDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}
