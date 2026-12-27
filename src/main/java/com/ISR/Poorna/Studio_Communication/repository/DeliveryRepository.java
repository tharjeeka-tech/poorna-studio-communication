package com.ISR.Poorna.Studio_Communication.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ISR.Poorna.Studio_Communication.dto.DeliveryUpdateDto;
import com.ISR.Poorna.Studio_Communication.model.DeliveryModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class DeliveryRepository {
	
	@PersistenceContext
	private EntityManager entityManager; 
	
	public String deliveryInsert(String paymentId, String customerId,
			String deliveryAddress, String deliveryMethod, String deliveryStatus, String date,
			String remark) {
	
	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_delivery_insert")
			.registerStoredProcedureParameter("paymentId", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("deliveryAddress", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("deliveryMethod", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("deliveryStatus", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("date", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("remark", String.class, ParameterMode.IN)
			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	
	query.setParameter("paymentId", paymentId);
	query.setParameter("customerId", customerId);
	query.setParameter("deliveryAddress", deliveryAddress);
	query.setParameter("deliveryMethod", deliveryMethod);
	query.setParameter("deliveryStatus", deliveryStatus);
	query.setParameter("date", date);
	query.setParameter("remark", remark);
	
	try{
        query.execute();
        return (String) query.getOutputParameterValue("result");
		}
		catch(Exception e) {
			throw new RuntimeException("Delivery Insert Failed" , e);
		}
	}
	
	
	public String deliveryUpdate(DeliveryUpdateDto deliveryUpdateDto) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_delivery_update")
				.registerStoredProcedureParameter("deliveryId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("paymentId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("deliveryAddress", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("deliveryMethod", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("deliveryStatus", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("date", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("trackingNo", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("remark", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("deliveryId", deliveryUpdateDto.getDeliveryId());
		query.setParameter("paymentId", deliveryUpdateDto.getPaymentId());
		query.setParameter("customerId", deliveryUpdateDto.getCustomerId());
		query.setParameter("deliveryAddress", deliveryUpdateDto.getDeliveryAddress());
		query.setParameter("deliveryMethod", deliveryUpdateDto.getDeliveryMethod());
		query.setParameter("deliveryStatus", deliveryUpdateDto.getDeliveryStatus());
		query.setParameter("date", deliveryUpdateDto.getDate());
		query.setParameter("trackingNo", deliveryUpdateDto.getTrackingNo());
		query.setParameter("remark", deliveryUpdateDto.getRemark());
		
		try{
	        query.execute();
	        return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Delivery updated Failed" , e);
			}
	}
	
	@SuppressWarnings("unchecked")
	public List<DeliveryModel> deliveryGetId(String deliveryId){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_delivery_getId", DeliveryModel.class)
				.registerStoredProcedureParameter("deliveryId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.setParameter("deliveryId", deliveryId);
		
		return query.getResultList();
				
	}
    
	 public String deliveryDelete(String deliveryId) {
	    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_delivery_delete")
	    			.registerStoredProcedureParameter("deliveryId", String.class, ParameterMode.IN)
	    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	    	
	    	query.setParameter("deliveryId", deliveryId);
	    	try{
		          query.execute();
		          return (String) query.getOutputParameterValue("result");
				}
				catch(Exception e) {
					throw new RuntimeException("Booking Deleted Failed" , e);
				}
	    }

	
}
