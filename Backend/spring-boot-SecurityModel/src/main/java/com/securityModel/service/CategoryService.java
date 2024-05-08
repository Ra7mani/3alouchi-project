package com.securityModel.service;

import com.securityModel.models.Acheteur;
import com.securityModel.models.Category;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;

public interface CategoryService {
    ResponceAPIObjet create(Category entity);
    ResponceAPI getAll();
    ResponceAPIObjet getById(Long id);
    ResponceAPIObjet update(Category entity,Long id);
    ResponceAPIObjet delete(Long id);
}
