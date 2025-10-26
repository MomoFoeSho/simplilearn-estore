package com.simplilearn.estore.endUser.dao;

import com.simplilearn.estore.admin.model.Order;
import com.simplilearn.estore.admin.model.User;

public interface IOrderDAO {

	public Boolean placeOrder(User user, Order order);
	public Order getOrderDetails(int orderId);
	
}
