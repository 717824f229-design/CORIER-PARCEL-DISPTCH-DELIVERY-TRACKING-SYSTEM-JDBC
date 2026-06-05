package com.courier.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.courier.bean.DeliveryStatus;
import com.courier.bean.Parcel;
import com.courier.util.DBUtil;
public class DeliveryStatusDAO {
	Connection con=DBUtil.getInstance().getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
public int generateStatusID() {
	int sid=0;
	try {
		ps=con.prepareStatement("SELECT MAX(Status_ID) FROM DELIVERY_STATUS_TBL");
		rs=ps.executeQuery();
		if(rs.next()) {
			sid=rs.getInt(1);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return sid+1;
}
public boolean recordStatus(DeliveryStatus status) {
	try {
		ps=con.prepareStatement("INSERT INTO DELIVERY_STATUS_TBL VALUES(?,?,?,?,?)");
		ps.setInt(1, status.getStatusID());
		ps.setInt(2, status.getDispatchID());
		ps.setTimestamp(3, status.getStatusTimestamp());
		ps.setString(4,status.getLocation());
		ps.setString(5, status.getStatus());
		int rows=ps.executeUpdate();
		return rows>0;
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return false;

}
public List<DeliveryStatus> viewStatusHistory(int dispatchID){
	List<DeliveryStatus> deliveryList=new ArrayList<>();
	try {
		ps=con.prepareStatement("SELECT * FROM DELIVERY_STATUS_TBL WHERE Dispatch_ID=?");
		ps.setInt(1, dispatchID);
		rs=ps.executeQuery();
		while(rs.next()) {
		DeliveryStatus ds=new DeliveryStatus();
		ds.setStatusID(rs.getInt(1));
		ds.setDispatchID(rs.getInt(2));
		ds.setStatusTimestamp(rs.getTimestamp(3));
		ds.setLocation(rs.getString(4));
		ds.setStatus(rs.getString(5));
		deliveryList.add(ds);
			
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return deliveryList;
}
}
