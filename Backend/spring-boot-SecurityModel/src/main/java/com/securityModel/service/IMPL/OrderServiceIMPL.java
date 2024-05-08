package com.securityModel.service.IMPL;

import com.securityModel.models.Order;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.models.Vendeur;
import com.securityModel.repository.OrderRepository;
import com.securityModel.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceIMPL implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Override
    public ResponceAPIObjet create(Order entity) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();

        try {

            responceApiObjet.setMessage("Order added ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(orderRepository.save(entity));
            return responceApiObjet;
        } catch (Exception e) {
            responceApiObjet.setMessage("Order not added !" + e.getMessage());
            responceApiObjet.setStatus(400);
            return responceApiObjet;
        }
    }

    @Override
    public ResponceAPI getAll() {
        ResponceAPI responceApi = new ResponceAPI();
        List<Order> category = orderRepository.findAll();
        try {
            if (category.size() > 0) {
                responceApi.setMessage("List of orders : ");
                responceApi.setStatus(200);
                responceApi.setData(orderRepository.findAll());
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
            if (orderRepository.findById(id) != null) {
                responceApiObjet.setData(orderRepository.findById(id));
                responceApiObjet.setStatus(200);
                responceApiObjet.setMessage("Order found");

            }
        }
        catch (Exception e){
            responceApiObjet.setStatus(406);
            responceApiObjet.setMessage("order Not found !!");

        }

        return responceApiObjet;
    }

    @Override
    public ResponceAPIObjet update(Order order, Long id) {
        ResponceAPIObjet responceApiObjet = new ResponceAPIObjet();
        Order client1 = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found !"));
        try {
            if (client1 != null) {
                order.setId(id);
                order.setDate(order.getDate() == null ? client1.getDate() : order.getDate());
                order.setImage(order.getImage() == null ? client1.getImage() : order.getImage());
                order.setRef(order.getRef() == null ? client1.getRef() : order.getRef());
                order.setAcheteur(order.getAcheteur() == null ? client1.getAcheteur() : order.getAcheteur());
                order.setProduct(order.getProduct() == null ? client1.getProduct() : order.getProduct());



                ;
                responceApiObjet.setMessage("Order updated ");
                responceApiObjet.setStatus(200);
                responceApiObjet.setData(orderRepository.save(order));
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
        Order c = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));

        if (c != null) {
            orderRepository.deleteById(id);
            responceApiObjet.setMessage("Order deleted ");
            responceApiObjet.setStatus(200);
            responceApiObjet.setData(c);
            return responceApiObjet;
        } else {
            responceApiObjet.setMessage("Order not deleted !");
            responceApiObjet.setStatus(406);
            return responceApiObjet;
        }
    }
}
