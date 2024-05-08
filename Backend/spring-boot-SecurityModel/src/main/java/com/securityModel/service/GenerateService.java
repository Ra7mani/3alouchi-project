package com.securityModel.service;

import java.util.List;

public interface GenerateService <T>{
    T create(T entity);
    List <T>getAll();
    T getById(Long id);
    T update(T entity);
    void delete(Long id);
}
