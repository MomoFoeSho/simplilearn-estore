package com.simplilearn.estore.endUser.service;

import com.simplilearn.estore.admin.model.Order;
import com.simplilearn.estore.admin.model.User;

public interface IOrderService {

	public Boolean placeOrder(User user, Order order);
	
}
