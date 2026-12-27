package com.ISR.Poorna.Studio_Communication.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.ISR.Poorna.Studio_Communication.dto.CustomerInsertDto;
import com.ISR.Poorna.Studio_Communication.model.CustomerModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository 
public class CustomerRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String customerInsert(String customerId, String cName,String cPhone,String cAddress,
			String cEmail,String cPassword) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_insert")
				.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cName", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cPhone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cAddress", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cEmail", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cPassword", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("customerId", customerId);
		query.setParameter("cName", cName);
		query.setParameter("cPhone", cPhone);
		query.setParameter("cAddress", cAddress);
		query.setParameter("cEmail", cEmail);
		query.setParameter("cPassword", cPassword);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Insert Failed: " , e);
			}
	}

	public String customerUpdate(CustomerInsertDto customerInsertDto) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_update")
				.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cName", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cPhone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cAddress", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cEmail", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cPassword", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("customerId", customerInsertDto.getCustomerId());
		query.setParameter("cName", customerInsertDto.getcName());
		query.setParameter("cPhone", customerInsertDto.getcPhone());
		query.setParameter("cAddress",customerInsertDto.getcAddress());
		query.setParameter("cEmail", customerInsertDto.getcEmail());
		query.setParameter("cPassword", customerInsertDto.getcPassword());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Updated Failed: " , e);
			}
	}
	
	public Map<String , String> customerLogin(String cEmail,String cPassword){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_login")
				.registerStoredProcedureParameter("cEmail", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("cPassword", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("cName", String.class, ParameterMode.OUT);
		
		query.setParameter("cEmail", cEmail);
		query.setParameter("cPassword", cPassword);		
		query.execute();
		
		Map<String, String> result = new HashMap<>();
		result.put("result", (String) query.getOutputParameterValue("result"));
		result.put("cName", (String) query.getOutputParameterValue("cName"));
		
		return result;
	}
	
	@SuppressWarnings("unchecked")
	public List<CustomerModel> customerGetId(String customerId){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_getId", CustomerModel .class)
				.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.setParameter("customerId", customerId);		
		 List<CustomerModel> list = query.getResultList();
		    String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;			
	}
	
	 @SuppressWarnings("unchecked")
		public List<CustomerModel> customerAll(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_all", CustomerModel.class);					
			return query.getResultList();
		}
	    
	 public String customerDelete(String customerId) {
	    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_customer_delete")
	    			.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
	    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	    	
	    	query.setParameter("customerId", customerId);
	    	try{
		          query.execute();
		          return (String) query.getOutputParameterValue("result");
				}
				catch(Exception e) {
					throw new RuntimeException("Booking Deleted Failed" , e);
				}
	    }
}
