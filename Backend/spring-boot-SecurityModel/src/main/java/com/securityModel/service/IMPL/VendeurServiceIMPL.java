package com.securityModel.service.IMPL;

import com.securityModel.models.Acheteur;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.models.Vendeur;
import com.securityModel.repository.AcheteurRepository;
import com.securityModel.repository.VendeurRepository;
import com.securityModel.service.VendeurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendeurServiceIMPL implements VendeurService {
    @Autowired
    private VendeurRepository vendeurRepository;
    @Override
    public ResponceAPIObjet create(Vendeur entity) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {

            responceApiObjet.setMessage("Vendeur added ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(vendeurRepository.save(entity));
            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("Vendeur not added !" + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPI getAll() {
        ResponceAPI responceApi = new ResponceAPI();
        List<Vendeur> category = vendeurRepository.findAll();
        try {
            if (category.size() > 0) {
                responceApi.setMessage("List of Vendeur : ");
                responceApi.setStatus(200);
                responceApi.setData(vendeurRepository.findAll());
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
            if (vendeurRepository.findById(id) != null) {
                responceApiObjet.setData(vendeurRepository.findById(id));
                responceApiObjet.setStatus(200);
                responceApiObjet.setMessage("Vendeur found");

            }
        }
        catch (Exception e){
            responceApiObjet.setStatus(406);
            responceApiObjet.setMessage("Vendeur Not found !!");

        }

        return responceApiObjet;
    }

    @Override
    public ResponceAPIObjet update(Vendeur vendeur, Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Vendeur client1 = vendeurRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found !"));
        try {
            if (client1 != null) {
                vendeur.setId(id);
                vendeur.setEmail(vendeur.getEmail() == null ? client1.getEmail() : vendeur.getEmail());
                vendeur.setUsername(vendeur.getUsername() == null ? client1.getUsername() : vendeur.getUsername());
                vendeur.setImage(vendeur.getImage() == null ? client1.getImage() : vendeur.getImage());
                vendeur.setPassword(vendeur.getPassword() == null ? client1.getPassword() : vendeur.getPassword());               ;
                responceApiObjet.setMessage("Acheteur updated ");
                responceApiObjet.setStatus(200);
                responceApiObjet.setData(vendeurRepository.save(vendeur));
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
        Vendeur c = vendeurRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));

        if (c != null) {
            vendeurRepository.deleteById(id);
            responceApiObjet.setMessage("Vendeur deleted ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(c);
            return responceApiObjet;
        } else {
            responceApiObjet.setMessage("Vendeur not deleted !");
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }
}
