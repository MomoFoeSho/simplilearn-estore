package com.simplilearn.estore.endUser.service;

import com.simplilearn.estore.admin.model.Order;
import com.simplilearn.estore.admin.model.User;
import com.simplilearn.estore.endUser.dao.IOrderDAO;
import com.simplilearn.estore.endUser.dao.OrderDAO;

public class OrderService implements IOrderService {
	
	IOrderDAO dao;
	
	public OrderService() {
		dao = new OrderDAO();
		}
	
	@Override
		public Boolean placeOrder(User user, Order order) {
			
			return dao.placeOrder(user, order);
	}
	
}
