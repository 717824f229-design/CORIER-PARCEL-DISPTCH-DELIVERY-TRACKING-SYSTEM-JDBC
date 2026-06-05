package com.courier.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.courier.bean.Parcel;
import com.courier.util.DBUtil;
public class ParcelDAO {
	
	Connection con=DBUtil.getInstance().getDBConnection();
	PreparedStatement ps;

public Parcel findParcel(String parcelID) {
	Parcel parcel=null;
	try {
		String query="SELECT * FROM PARCEL_TBL WHERE Parcel_ID=?";
		ps=con.prepareStatement(query);
		ps.setString(1, parcelID);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			parcel=new Parcel();
			parcel.setParcelID(rs.getString("Parcel_ID"));
			parcel.setSenderName(rs.getString("Sender_Name"));
			parcel.setRecipientName(rs.getString("Recipient_Name"));
			parcel.setOrigin(rs.getString("Origin"));
			parcel.setDestination(rs.getString("Destination"));
			parcel.setWeight(rs.getDouble("Weight"));
			parcel.setDimensions(rs.getString("Dimensions"));
			parcel.setCurrentStatus(rs.getString("Current_Status"));
			return parcel;
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return null;
}
public List<Parcel> viewAllParcels(){
	List<Parcel> parcelList=new ArrayList<>();
	try {
		ps=con.prepareStatement("SELECT * FROM PARCEL_TBL");
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			Parcel p=new Parcel();
			p.setParcelID(rs.getString("Parcel_ID"));
			p.setSenderName(rs.getString("Sender_Name"));
			p.setRecipientName(rs.getString("Recipient_Name"));
			p.setOrigin(rs.getString("Origin"));
			p.setDestination(rs.getString("Destination"));
			p.setWeight(rs.getDouble("Weight"));
			p.setDimensions(rs.getString("Dimensions"));
			p.setCurrentStatus(rs.getString("Current_Status"));
			parcelList.add(p);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return parcelList;
}
public boolean insertParcel(Parcel parcel) {
	try {
		ps=con.prepareStatement("INSERT INTO PARCEL_TBL VALUES(?,?,?,?,?,?,?,?)");
		ps.setString(1, parcel.getParcelID());
		ps.setString(2, parcel.getSenderName());
		ps.setString(3, parcel.getRecipientName());
		ps.setString(4, parcel.getOrigin());
		ps.setString(5, parcel.getDestination());
		ps.setDouble(6,parcel.getWeight());
		ps.setString(7, parcel.getDimensions());
		ps.setString(8, parcel.getCurrentStatus());
		int rows=ps.executeUpdate();
		return rows>0;
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return false;
}
public boolean updateParcelStatus(String parcelID,String newStatus) {
	try {
		ps=con.prepareStatement("UPDATE PARCEL_TBL SET Current_Status=? WHERE Parcel_ID=?" );
		ps.setString(1,newStatus);
		ps.setString(2, parcelID);
		int rows=ps.executeUpdate();
		return rows>0;
		
	}catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return false;
}
public boolean deleteParcel(String parcelID) {
	try {
		ps=con.prepareStatement("DELETE FROM PARCEL_TBL WHERE Parcel_ID=?");
		ps.setString(1, parcelID);
		int val=ps.executeUpdate();
		return val>0;
	}catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}

}
