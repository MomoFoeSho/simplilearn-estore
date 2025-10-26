package com.simplilearn.estore.endUser.dao;

import java.util.HashMap;
import java.util.Map;

import com.simplilearn.estore.admin.model.Order;
import com.simplilearn.estore.admin.model.User;

public class OrderDAO implements IOrderDAO {

	
	Map<Integer, User>userEntry;
	Map<Integer, Order>orderEntry;
	
	public OrderDAO() {
	userEntry = new HashMap<Integer, User>();
	orderEntry = new HashMap<Integer, Order>();
	
	}
	
	@Override
	public Boolean placeOrder(User user, Order order) {
		
		return true;
	}

	@Override
	public Order getOrderDetails(int orderId) {
		Order order = new Order();
		
		return order;
	}

}
