package com.securityModel.service.IMPL;

import com.securityModel.models.Category;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.models.Subcategory;
import com.securityModel.repository.CategoryRepository;
import com.securityModel.repository.SubcategoryRepository;
import com.securityModel.service.SubcategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubcategoryServiceIMPL implements SubcategoryService {
    @Autowired
    private SubcategoryRepository subcategoryRepository;
    @Override
    public ResponceAPIObjet create(Subcategory entity) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {

            responceApiObjet.setMessage("SubCategory added ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(subcategoryRepository.save(entity));
            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("SubCategory not added !" + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPI getAll() {
        ResponceAPI responceApi = new ResponceAPI();
        List<Subcategory> subcategory = subcategoryRepository.findAll();
        try {
            if (subcategory.size() > 0) {
                responceApi.setMessage("List of SubCategories : ");
                responceApi.setStatus(200);
                responceApi.setData(subcategoryRepository.findAll());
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
            if (subcategoryRepository.findById(id) != null) {
                responceApiObjet.setData(subcategoryRepository.findById(id));
                responceApiObjet.setStatus(200);
                responceApiObjet.setMessage("SubCategory found");

            }
        }
        catch (Exception e){
            responceApiObjet.setStatus(406);
            responceApiObjet.setMessage("SubCategory Not found !!");

        }

        return responceApiObjet;
    }

    @Override
    public ResponceAPIObjet update(Subcategory entity, Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Subcategory object = subcategoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found !"));
        try {
            if (object != null) {
                entity.setId(id);
                entity.setDescription(entity.getDescription() == null ? object.getDescription() : entity.getDescription());
                entity.setTitle(entity.getTitle() == null ? object.getTitle() : entity.getTitle());
                responceApiObjet.setMessage("SubCategory updated ");
                responceApiObjet.setStatus(200);
                responceApiObjet.setData(subcategoryRepository.save(entity));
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
        Subcategory entity = subcategoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));

        if (entity != null) {
            subcategoryRepository.deleteById(id);
            responceApiObjet.setMessage("SubCategory deleted ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(entity);
            return responceApiObjet;
        } else {
            responceApiObjet.setMessage("SubCategory not deleted !");
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }
}
