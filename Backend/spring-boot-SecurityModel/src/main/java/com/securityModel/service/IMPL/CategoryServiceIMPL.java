package com.securityModel.service.IMPL;

import com.securityModel.models.*;
import com.securityModel.repository.CategoryRepository;
import com.securityModel.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceIMPL implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public ResponceAPIObjet create(Category entity) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {

            responceApiObjet.setMessage("Category added ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(categoryRepository.save(entity));
            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("Category not added !" + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPI getAll() {
        ResponceAPI responceApi = new ResponceAPI();
        List<Category> category = categoryRepository.findAll();
        try {
            if (category.size() > 0) {
                responceApi.setMessage("List of Categories : ");
                responceApi.setStatus(200);
                responceApi.setData(categoryRepository.findAll());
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
            if (categoryRepository.findById(id) != null) {
                responceApiObjet.setData(categoryRepository.findById(id));
                responceApiObjet.setStatus(200);
                responceApiObjet.setMessage("Category found");

            }
        }
        catch (Exception e){
            responceApiObjet.setStatus(406);
            responceApiObjet.setMessage("Category Not found !!");

        }

        return responceApiObjet;
    }

    @Override
    public ResponceAPIObjet update(Category entity, Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Category object = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found !"));
        try {
            if (object != null) {
                entity.setId(id);
                entity.setDescription(entity.getDescription() == null ? object.getDescription() : entity.getDescription());
                entity.setTitle(entity.getTitle() == null ? object.getTitle() : entity.getTitle());
                responceApiObjet.setMessage("Category updated ");
                responceApiObjet.setStatus(200);
                responceApiObjet.setData(categoryRepository.save(entity));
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
        Category entity = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));

        if (entity != null) {
            categoryRepository.deleteById(id);
            responceApiObjet.setMessage("Category deleted ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(entity);
            return responceApiObjet;
        } else {
            responceApiObjet.setMessage("Category not deleted !");
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }
}
