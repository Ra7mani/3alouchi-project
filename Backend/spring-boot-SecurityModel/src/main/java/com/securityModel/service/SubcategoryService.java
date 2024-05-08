package com.securityModel.service;

import com.securityModel.models.Category;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.models.Subcategory;

public interface SubcategoryService {
    ResponceAPIObjet create(Subcategory entity);
    ResponceAPI getAll();
    ResponceAPIObjet getById(Long id);
    ResponceAPIObjet update(Subcategory entity,Long id);
    ResponceAPIObjet delete(Long id);
}
