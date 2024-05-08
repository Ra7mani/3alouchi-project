package com.securityModel.service.IMPL;

import com.securityModel.models.*;
import com.securityModel.repository.ProductRepository;
import com.securityModel.service.ProductService;
import com.securityModel.utils.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ProductServiceIMPL implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private StorageService storageService;
    @Override
    public ResponceAPIObjet create(Product entity) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {

            responceApiObjet.setMessage("Product added ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(productRepository.save(entity));
            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("Product not added !" + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPIObjet createimg(Product entity, MultipartFile file) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {
            String image = storageService.store(file);
            entity.setImage(image);

            responceApiObjet.setMessage("Staff created with image");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(productRepository.save(entity));

            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("Staff not created with image! " + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }



    @Override
    public ResponceAPI getAll() {
        ResponceAPI responceApi = new ResponceAPI();
        List<Product> entity = productRepository.findAll();
        try {
            if (entity.size() > 0) {
                responceApi.setMessage("List of Products : ");
                responceApi.setStatus(200);
                responceApi.setData(productRepository.findAll());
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
            if (productRepository.findById(id) != null) {
                responceApiObjet.setData(productRepository.findById(id));
                responceApiObjet.setStatus(200);
                responceApiObjet.setMessage("Product found");

            }
        }
        catch (Exception e){
            responceApiObjet.setStatus(406);
            responceApiObjet.setMessage("Product Not found !!");

        }

        return responceApiObjet;
    }

    @Override
    public ResponceAPIObjet update(Product entity, Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Product object = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found !"));
        try {
            if (object != null) {
                entity.setId(id);
                entity.setDescription(entity.getDescription() == null ? object.getDescription() : entity.getDescription());
                entity.setImage(entity.getImage() == null ? object.getImage() : entity.getImage());
                entity.setName(entity.getName() == null ? object.getName() : entity.getName());
                entity.setPrice(entity.getPrice() == 0 ? object.getPrice() : entity.getPrice());
                responceApiObjet.setMessage("Product updated ");
                responceApiObjet.setStatus(200);
                responceApiObjet.setData(productRepository.save(entity));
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
        Product entity = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));

        if (entity != null) {
            productRepository.deleteById(id);
            responceApiObjet.setMessage("Product deleted ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(entity);
            return responceApiObjet;
        } else {
            responceApiObjet.setMessage("Product not deleted !");
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }
    }

