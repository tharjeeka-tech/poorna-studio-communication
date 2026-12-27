package com.ISR.Poorna.Studio_Communication.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Repository;
import com.ISR.Poorna.Studio_Communication.dto.PaymentInsertDto;
import com.ISR.Poorna.Studio_Communication.model.PaymentModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class PaymentRepository {
	
	@PersistenceContext
	private EntityManager entityManager; 
	
	public String paymentInsert(String paymentId,String invoiceId,BigDecimal paidAmount,String paymentDate,
			String paymentMethod,String status) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_insert")
				.registerStoredProcedureParameter("paymentId", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("invoiceId", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("paidAmount", BigDecimal.class,ParameterMode.IN)
				.registerStoredProcedureParameter("paymentDate", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("paymentMethod", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class,ParameterMode.OUT);
		
		query.setParameter("paymentId", paymentId);
		query.setParameter("invoiceId", invoiceId);
		query.setParameter("paidAmount", paidAmount);
		query.setParameter("paymentDate", paymentDate);
		query.setParameter("paymentMethod", paymentMethod);
		query.setParameter("status", status);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Payment inserted Failed" , e);
			}		
	}
	
	public String paymentUpdate(PaymentInsertDto paymentInsertDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_update")
				.registerStoredProcedureParameter("paymentId", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("invoiceId", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("paidAmount", BigDecimal.class,ParameterMode.IN)
				.registerStoredProcedureParameter("paymentDate", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("paymentMethod", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("status", String.class,ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class,ParameterMode.OUT);
		
		query.setParameter("paymentId", paymentInsertDto.getPaymentId());
		query.setParameter("invoiceId", paymentInsertDto.getInvoiceId());
		query.setParameter("paidAmount", paymentInsertDto.getPaidAmount());
		query.setParameter("paymentDate", paymentInsertDto.getPaymentDate());
		query.setParameter("paymentMethod", paymentInsertDto.getPaymentMethod());
		query.setParameter("status", paymentInsertDto.getStatus());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Payment updated Failed" , e);
			}				
	}
	
	@SuppressWarnings("unchecked")
	public List<PaymentModel> paymentGetId(String paymentId){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_getId", PaymentModel.class)
				.registerStoredProcedureParameter("paymentId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.setParameter("paymentId", paymentId);
		
		 List<PaymentModel> list = query.getResultList();
		    String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;	
	}
	
	 public String paymentDelete(String paymentId) {
	    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_delete")
	    			.registerStoredProcedureParameter("paymentId", String.class, ParameterMode.IN)
	    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	    	
	    	query.setParameter("paymentId", paymentId);
	    	try{
		          query.execute();
		          return (String) query.getOutputParameterValue("result");
				}
				catch(Exception e) {
					throw new RuntimeException("Payment Deleted Failed" , e);
				}
	    }
	 
	 @SuppressWarnings("unchecked")
	 public List<PaymentModel> paymentAll() {		 
		 StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_payment_all", PaymentModel.class);
		 				 return query.getResultList();
	 }
	 
	 public List<PaymentModel> paymentPending() {

		    return entityManager.createQuery(
		            "SELECT p FROM PaymentModel p WHERE p.status = :status",
		            PaymentModel.class)
		            .setParameter("status", "Partial")
		            .getResultList();
		}
	 
}
