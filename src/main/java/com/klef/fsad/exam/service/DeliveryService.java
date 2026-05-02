package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository repository;

    // Add Delivery
    public Delivery addDelivery(Delivery delivery) 
    {
        return repository.save(delivery);
    }

    // Delete Delivery
    public String deleteDelivery(Long id) 
    {
        if(repository.existsById(id)) {
            repository.deleteById(id);
            return "Delivery Deleted Successfully";
        }
        return "Delivery Not Found";
    }
}