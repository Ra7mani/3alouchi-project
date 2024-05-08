package com.securityModel.service;

import com.securityModel.models.Acheteur;
import com.securityModel.models.Product;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import org.springframework.web.multipart.MultipartFile;

public interface ProductService {
    ResponceAPIObjet create(Product entity);
    ResponceAPIObjet createimg(Product entity, MultipartFile file);

    ResponceAPI getAll();
    ResponceAPIObjet getById(Long id);
    ResponceAPIObjet update(Product entity,Long id);
    ResponceAPIObjet delete(Long id);
}
