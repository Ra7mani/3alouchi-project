package com.securityModel.service;

import com.securityModel.models.Acheteur;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.models.Vendeur;

public interface VendeurService {
    ResponceAPIObjet create(Vendeur entity);
    ResponceAPI getAll();
    ResponceAPIObjet getById(Long id);
    ResponceAPIObjet update(Vendeur entity,Long id);
    ResponceAPIObjet delete(Long id);
}
