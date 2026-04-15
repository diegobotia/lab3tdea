/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tdea.logica;

import com.tdea.model.MicroMarket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 *
 * @author Diego
 */
@Stateless
public class ZipCodeManager implements ZipCodeManagerLocal {

    @PersistenceContext(unitName = "com.tdea_lab3tdea-ejb_ejb_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    public List<MicroMarket> getZipCodes() {
        Query query = em.createNamedQuery("MicroMarket.findAll");
        return query.getResultList();
    }
    
    

    
 
   
}
