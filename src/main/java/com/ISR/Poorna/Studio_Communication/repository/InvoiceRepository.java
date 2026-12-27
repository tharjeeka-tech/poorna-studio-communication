package com.ISR.Poorna.Studio_Communication.repository;


import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.ISR.Poorna.Studio_Communication.dto.InvoiceInsertDto;
import com.ISR.Poorna.Studio_Communication.model.InvoiceModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class InvoiceRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String invoiceInsert(String invoiceId, String bookingId, BigDecimal basicAmount,
           BigDecimal discountPercent,  String invoiceDate) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_insert")
				.registerStoredProcedureParameter("invoiceId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("bookingId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("basicAmount",  BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("discountPercent",  BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("invoiceDate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("invoiceId", invoiceId);
		query.setParameter("bookingId", bookingId);
		query.setParameter("basicAmount", basicAmount);
		query.setParameter("discountPercent", discountPercent);
		query.setParameter("invoiceDate", invoiceDate);
		
		try {
			query.execute();
			return (String)query.getOutputParameterValue("result");
		}
		catch(Exception e) {
		    e.printStackTrace(); 
		    throw new RuntimeException(e.getMessage());
		}
	}

	public String invoiceUpdate(InvoiceInsertDto invoiceInsertDto) {
		

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_update")
				.registerStoredProcedureParameter("invoiceId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("bookingId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("basicAmount",  BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("discountPercent",  BigDecimal.class, ParameterMode.IN)
				.registerStoredProcedureParameter("invoiceDate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("invoiceId", invoiceInsertDto.getInvoiceId());
		query.setParameter("bookingId", invoiceInsertDto.getBookingId());
		query.setParameter("basicAmount", invoiceInsertDto.getBasicAmount());
		query.setParameter("discountPercent", invoiceInsertDto.getDiscountPercent());
		query.setParameter("invoiceDate", invoiceInsertDto.getInvoiceDate());
		
		try {
			query.execute();
			return (String)query.getOutputParameterValue("result");
		}
		catch(Exception e) {
			throw new RuntimeException("Invoice updated failed", e);
		}		
	}
	
	@SuppressWarnings("unchecked")
	public List<InvoiceModel> invoiceGetId(String invoiceId){

	    StoredProcedureQuery query = entityManager
	        .createStoredProcedureQuery("sp_invoice_getId", InvoiceModel.class)
	        .registerStoredProcedureParameter("invoiceId", String.class, ParameterMode.IN)
	        .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT) 
	        .setParameter("invoiceId", invoiceId);

	    List<InvoiceModel> list = query.getResultList();
	    String result = (String) query.getOutputParameterValue("result"); 
	    System.out.println(result); 
	    return list;
	}
	
	 public String invoiceDelete(String invoiceId) {
	    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_delete")
	    			.registerStoredProcedureParameter("invoiceId", String.class, ParameterMode.IN)
	    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	    	
	    	query.setParameter("invoiceId", invoiceId);
	    	try{
		          query.execute();
		          return (String) query.getOutputParameterValue("result");
				}
				catch(Exception e) {
					throw new RuntimeException("Invoice Deleted Failed" , e);
				}
	    }
	 
	 @SuppressWarnings("unchecked")
		public List<InvoiceModel> getAllInvoice(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_invoice_all", InvoiceModel.class);
			
			query.execute();
			return query.getResultList();
		}
	 
	 
	 public InvoiceModel getInvoiceById(String invoiceId) {
		 
		 List<InvoiceModel> list = entityManager
				 .createQuery("From InvoiceModel where invoiceId=:invoiceId", InvoiceModel.class)
				 .setParameter("invoiceId", invoiceId)
				 .getResultList();
		 
		 if(list.isEmpty()) { 
			 return null; 
		 }
		 else {
			return list.get(0); 
		 }
	 }
	
}
