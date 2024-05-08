package com.securityModel.service;

import com.securityModel.models.Acheteur;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;

public interface AcheteurService {
    ResponceAPIObjet create(Acheteur entity);
    ResponceAPI getAll();
    ResponceAPIObjet getById(Long id);
    ResponceAPIObjet update(Acheteur entity,Long id);
    ResponceAPIObjet delete(Long id);
}
