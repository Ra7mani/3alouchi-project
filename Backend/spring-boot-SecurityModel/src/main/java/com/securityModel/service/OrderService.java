package com.securityModel.service;

import com.securityModel.models.Acheteur;
import com.securityModel.models.Order;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;

public interface OrderService {
    ResponceAPIObjet create(Order entity);
    ResponceAPI getAll();
    ResponceAPIObjet getById(Long id);
    ResponceAPIObjet update(Order entity,Long id);
    ResponceAPIObjet delete(Long id);
}
