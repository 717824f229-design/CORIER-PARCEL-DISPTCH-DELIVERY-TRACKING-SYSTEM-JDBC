package com.courier.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.courier.bean.Dispatch;
import com.courier.bean.Parcel;
import com.courier.util.DBUtil;
public class DispatchDAO {
	Connection con=DBUtil.getInstance().getDBConnection();
	PreparedStatement ps;
public int generateDispatchID() {
	int id=0;
	try{
		ps=con.prepareStatement("SELECT MAX(Dispatch_ID) FROM DISPATCH_TBL");
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			id=rs.getInt(1);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return id+1;
}
public boolean recordDispatch(Dispatch dispatch) {
	
	try {
		ps=con.prepareStatement("INSERT INTO DISPATCH_TBL VALUES(?,?,?,?,?,?)");
		ps.setInt(1, dispatch.getDispatchID());
		ps.setString(2, dispatch.getParcelID());
		ps.setString(3, dispatch.getVehicleID());
		ps.setDate(4, dispatch.getDispatchedDate());
		ps.setDate(5, dispatch.getExpectedDeliveryDate());
		ps.setString(6,dispatch.getStatus());
		int rows=ps.executeUpdate();
		return rows>0;
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return false;
}
public boolean cancelDispatch(int dispatchID) {
	try {
		ps=con.prepareStatement("UPDATE DISPATCH_TBL SET Status=? WHERE Dispatch_ID=?");
		ps.setString(1, "CANCELLED");
		ps.setInt(2, dispatchID);
		int val=ps.executeUpdate();
		return val>0;
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return false;
	
}
public Dispatch findDispatch(int dispatchID) {
	Dispatch dispatch=null;
	try {
		String query="SELECT * FROM DISPATCH_TBL WHERE Dispatch_ID=?";
		ps=con.prepareStatement(query);
		ps.setInt(1, dispatchID);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			dispatch=new Dispatch();
			dispatch.setDispatchID(rs.getInt("Dispatch_ID"));
			dispatch.setParcelID(rs.getString("Parcel_ID"));
			dispatch.setVehicleID(rs.getString("Vehicle_ID"));
			dispatch.setDispatchedDate(rs.getDate("Dispatched_Date"));
			dispatch.setExpectedDeliveryDate(rs.getDate("Expected_Delivery_Date"));
			dispatch.setStatus(rs.getString("Status"));
			return dispatch;
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return null;
}
public boolean updateDispatchStatus(int dispatchID,String status) {
	try {
		ps=con.prepareStatement("UPDATE DISPATCH_TBL SET Status=? WHERE Dispatch_ID=?");
		ps.setString(1, status);
		ps.setInt(2, dispatchID);
		int rows=ps.executeUpdate();
		return rows>0;
	}catch(Exception e) {
		e.printStackTrace();
		return false;	
	}

}
}
