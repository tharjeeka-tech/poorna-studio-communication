package com.ISR.Poorna.Studio_Communication.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import com.ISR.Poorna.Studio_Communication.dto.ServiceInsertDto;
import com.ISR.Poorna.Studio_Communication.model.ServiceModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class ServiceRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String serviceInsert(String serviceId,String sName,String sPrice,
			String sDescription,String sStatus) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_insert")
				.registerStoredProcedureParameter("serviceId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sName", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sPrice", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sDescription", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sStatus", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("serviceId", serviceId);
		query.setParameter("sName", sName);
		query.setParameter("sPrice", sPrice);
		query.setParameter("sDescription", sDescription);
		query.setParameter("sStatus", sStatus);
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Service Insert Failed" , e);
			}			
	}

	public String serviceUpdate(ServiceInsertDto updateDto) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_update")
				.registerStoredProcedureParameter("serviceId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sName", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sPrice", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sDescription", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sStatus", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("serviceId", updateDto.getServiceId());
		query.setParameter("sName", updateDto.getsName());
		query.setParameter("sPrice", updateDto.getsPrice());
		query.setParameter("sDescription", updateDto.getsDescription());
		query.setParameter("sStatus", updateDto.getsStatus());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Service Updated Failed" , e);
			}			
	}
	
	@SuppressWarnings("unchecked")
	public List<ServiceModel> serviceGetId(String serviceId){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_getId", ServiceModel.class)
				.registerStoredProcedureParameter("serviceId", String.class, ParameterMode.IN)
			     .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT) 
				.setParameter("serviceId", serviceId);

	   List<ServiceModel> list = query.getResultList();
		    String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
	}
	
	public String serviceDelete(String serviceId) {
    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_delete")
    			.registerStoredProcedureParameter("serviceId", String.class, ParameterMode.IN)
    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
    	
    	query.setParameter("serviceId", serviceId);
    	try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
		catch(Exception e) {
				throw new RuntimeException("Service Deleted Failed" , e);
			}
    }
	
	

	 @SuppressWarnings("unchecked")
		public List<ServiceModel> getAllServices(){
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_service_all", ServiceModel.class);
			
			query.execute();
			return query.getResultList();
		}
}
