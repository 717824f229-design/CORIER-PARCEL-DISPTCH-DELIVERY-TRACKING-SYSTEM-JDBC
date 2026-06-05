package com.courier.service;
import com.courier.util.ActiveDispatchException;
import com.courier.util.DBUtil;
import com.courier.bean.Parcel;
import com.courier.bean.Dispatch;
import com.courier.bean.DeliveryStatus;
import com.courier.dao.ParcelDAO;
import com.courier.util.ParcelAlreadyDispatchedException;
import com.courier.util.ValidationException;
import com.courier.dao.DispatchDAO;
import com.courier.dao.DeliveryStatusDAO;
import java.util.List;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
public class DispatchService {
	Connection connection=DBUtil.getInstance().getDBConnection();
	PreparedStatement ps;
	private ParcelDAO parcelDAO=new ParcelDAO();
	private DispatchDAO dispatchDAO=new DispatchDAO();
	private DeliveryStatusDAO deliveryStatusDAO=new DeliveryStatusDAO();
		public Parcel viewParcelDetails(String parcelID) {
		if(parcelID == null || parcelID.trim().isEmpty())
		return null;
		Parcel p=parcelDAO.findParcel(parcelID);
		return p;
}		
public List<Parcel> viewAllParcels(){
	List<Parcel> parcelList=parcelDAO.viewAllParcels();
	return parcelList;
}
public boolean addNewParcel(Parcel parcel) {
	if((parcel.getSenderName())!=null && parcel.getWeight()>0 && parcel.getParcelID()!=null) {
		if(parcelDAO.insertParcel(parcel))
			return true;
		
	}
	return false;
}
public boolean removeParcel(String parcelID) throws ValidationException,ParcelAlreadyDispatchedException {
	if(parcelID == null|| parcelID.trim().isEmpty())
		throw new ValidationException();
	ResultSet rs=null;
	try {
		
		connection.setAutoCommit(false);
		Parcel parcel=parcelDAO.findParcel(parcelID);
		if(parcel==null) {
			return false;
		}
		 ps = connection.prepareStatement("SELECT Status FROM DISPATCH_TBL WHERE Parcel_ID=?");
		 ps.setString(1, parcelID);
		rs=ps.executeQuery();
		while(rs.next()) {
			String s=rs.getString("Status");
			if("DISPATCHED".equalsIgnoreCase(s) || "IN-TRANSIT".equalsIgnoreCase(s)) {
			throw new ActiveDispatchException();
			
			}
				
			}
		if(parcelDAO.deleteParcel(parcelID)) {
			connection.commit();
			return true;
			
		}
		else {
			connection.rollback();
			return false;
		}
		}catch(Exception e) {
			try {
		
			if(connection!=null)
				connection.rollback();
			}catch(SQLException ex) {
				ex.printStackTrace();
			}
			return false;
		}
	finally {
		try {
			if(ps!=null)
				ps.close();
			if(rs!=null)
				rs.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
public boolean dispatchParcel(String parcelID,String vehicleID,Date dispatchedDate,Date expectedDeliveryDate) throws ValidationException,ActiveDispatchException {

if(parcelID ==null||vehicleID==null||vehicleID.trim().isEmpty()||

		dispatchedDate==null || expectedDeliveryDate==null || dispatchedDate.after(expectedDeliveryDate)){
		throw new ValidationException();	
		}
		try {
			Parcel parcel=parcelDAO.findParcel(parcelID);
			if(parcel ==null) {
				return false;
		}
			if(!"READY".equalsIgnoreCase(parcel.getCurrentStatus())) {
				throw new ParcelAlreadyDispatchedException();
			}
			
			connection.setAutoCommit(false);
			int dispatchID=dispatchDAO.generateDispatchID();
			Dispatch dispatch=new Dispatch();
			dispatch.setDispatchID(dispatchID);
			dispatch.setParcelID(parcelID);
			dispatch.setVehicleID(vehicleID);
			dispatch.setDispatchedDate(dispatchedDate);
			dispatch.setExpectedDeliveryDate(expectedDeliveryDate);
			dispatch.setStatus("DISPATCHED");
			dispatchDAO.recordDispatch(dispatch);
			int statusID=deliveryStatusDAO.generateStatusID();
			DeliveryStatus status=new DeliveryStatus();
			status.setStatusID(statusID);
			status.setDispatchID(dispatchID);
			status.setStatus("IN-TRANSIT");
			status.setStatusTimestamp(new Timestamp(dispatchedDate.getTime()));
			deliveryStatusDAO.recordStatus(status);
			parcelDAO.updateParcelStatus(parcelID, "DISPATCHED");
			connection.commit();
			return true;
		}catch(Exception e) {
			try {
				connection.rollback();
			}catch(SQLException ex) {
				e.printStackTrace();
			}
			return false;
		}
		
}
public boolean recordDeliveryStatus(int dispatchID,String location,String status,Timestamp statusTimestamp) throws ValidationException {
	if(dispatchID<=0 || status==null|| status.trim().isEmpty()||statusTimestamp==null)
	{
		throw new ValidationException();
		}
	try {
		Dispatch dispatch=dispatchDAO.findDispatch(dispatchID);
		if(dispatch==null) {
			return false;
		}
		connection.setAutoCommit(false);
		int statusID=deliveryStatusDAO.generateStatusID();
		DeliveryStatus ds=new DeliveryStatus();
		ds.setStatusID(statusID);
		ds.setDispatchID(dispatchID);
		ds.setLocation(location);
		ds.setStatus(status);
		ds.setStatusTimestamp(statusTimestamp);
		deliveryStatusDAO.recordStatus(ds);
		String parcelID=dispatch.getParcelID();
		if("DELIVERED".equalsIgnoreCase(status)) {
			dispatchDAO.updateDispatchStatus(dispatchID,"COMPLETED");
			parcelDAO.updateParcelStatus(parcelID, "DELIVERED");
			
		}
		else if("FAILED".equalsIgnoreCase(status))
		{
			dispatchDAO.updateDispatchStatus(dispatchID,"CANCELLED");
			parcelDAO.updateParcelStatus(parcelID, "READY");
		}
		connection.commit();
		return true;
	}catch(Exception e) {
		try {
			connection.rollback();
		}catch(SQLException ex) {
			e.printStackTrace();
		}
		return false;
	}
}
public boolean cancelDispatch(int dispatchID) throws ValidationException {
	if(dispatchID<=0) {
		throw new ValidationException();
	}
	try {
		Dispatch dispatch=dispatchDAO.findDispatch(dispatchID);
		if(dispatch==null ||"COMPLETED".equalsIgnoreCase(dispatch.getStatus())||"CANCELLED".equalsIgnoreCase(dispatch.getStatus())) {
		return false;
		}
		connection.setAutoCommit(false);
		dispatchDAO.cancelDispatch(dispatchID);
		String parcelID=dispatch.getParcelID();
		parcelDAO.updateParcelStatus(parcelID, "READY");
		int statusID=deliveryStatusDAO.generateStatusID();
		DeliveryStatus status=new DeliveryStatus();
		status.setStatusID(statusID);
		status.setDispatchID(dispatchID);
		status.setStatus("CANCELLED");
		status.setStatusTimestamp(new Timestamp(System.currentTimeMillis()));
		deliveryStatusDAO.recordStatus(status);
		connection.commit();
		return true;
}catch(Exception e) {
	try {
		connection.rollback();
	}catch(SQLException ex) {
		e.printStackTrace();
	}
	return false;
}
}
}