package com.securityModel.service.IMPL;

import com.securityModel.models.Acheteur;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.repository.AcheteurRepository;
import com.securityModel.service.AcheteurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcheteurServiceIMPL implements AcheteurService {
    @Autowired
    private AcheteurRepository acheteurRepository;
    @Override
    public ResponceAPIObjet create(Acheteur entity) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {

            responceApiObjet.setMessage("Acheteur added ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(acheteurRepository.save(entity));
            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("Acheteur not added !" + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPI getAll() {
        ResponceAPI responceApi = new ResponceAPI();
        List<Acheteur> category = acheteurRepository.findAll();
        try {
            if (category.size() > 0) {
                responceApi.setMessage("List of Acheteur : ");
                responceApi.setStatus(200);
                responceApi.setData(acheteurRepository.findAll());
                return responceApi;
            } else {
                throw new RuntimeException("List vide ");
            }
        } catch (Exception e) {
            responceApi.setStatus(406);
            responceApi.setMessage("Error " + e.getMessage());
        }
        return responceApi;
    }

    @Override
    public ResponceAPIObjet getById(Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        try {
            if (acheteurRepository.findById(id) != null) {
                responceApiObjet.setData(acheteurRepository.findById(id));
                responceApiObjet.setStatus(200);
                responceApiObjet.setMessage("Acheteur found");

            }
        }
        catch (Exception e){
            responceApiObjet.setStatus(406);
            responceApiObjet.setMessage("Acheteur Not found !!");

        }

        return responceApiObjet;
    }

    @Override
    public ResponceAPIObjet update(Acheteur acheteur, Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Acheteur client1 = acheteurRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found !"));
        try {
            if (client1 != null) {
                acheteur.setId(id);
                acheteur.setEmail(acheteur.getEmail() == null ? client1.getEmail() : acheteur.getEmail());
                acheteur.setUsername(acheteur.getUsername() == null ? client1.getUsername() : acheteur.getUsername());
                acheteur.setImage(acheteur.getImage() == null ? client1.getImage() : acheteur.getImage());
                acheteur.setPassword(acheteur.getPassword() == null ? client1.getPassword() : acheteur.getPassword());
                responceApiObjet.setMessage("Acheteur updated ");
                responceApiObjet.setStatus(200);
                responceApiObjet.setData(acheteurRepository.save(acheteur));
                return responceApiObjet;
            } else {
                throw new RuntimeException("Id not found!");
            }
        } catch (Exception e) {
            responceApiObjet.setMessage("Error " + e.getMessage());
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPIObjet delete(Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Acheteur c = acheteurRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));

        if (c != null) {
            acheteurRepository.deleteById(id);
            responceApiObjet.setMessage("Acheteur deleted ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(c);
            return responceApiObjet;
        } else {
            responceApiObjet.setMessage("Acheteur not deleted !");
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }
}
