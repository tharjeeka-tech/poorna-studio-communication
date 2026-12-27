package com.ISR.Poorna.Studio_Communication.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;


import com.ISR.Poorna.Studio_Communication.model.AdminModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class AdminRepository {
	
	@PersistenceContext
	private EntityManager entityManager ;
	
//	public String adminInsert(String adminId,String adminName,String adminEmail,String adminPassword) {
//		
//		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_insert")
//				.registerStoredProcedureParameter("adminId", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("adminName", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("adminEmail", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("adminPassword", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
//		
//		query.setParameter("adminId", adminId);
//		query.setParameter("adminName", adminName);
//		query.setParameter("adminEmail", adminEmail);
//		query.setParameter("adminPassword", adminPassword);
//	
//		try{
//	          query.execute();
//	          return (String) query.getOutputParameterValue("result");
//			}
//			catch(Exception e) {
//				throw new RuntimeException("Admin Insert Failed" , e);
//			}		
//	}
	
//	public String adminUpdate(AdminInsertDto  adminInsertDto) {		
//		
//		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_update")
//				.registerStoredProcedureParameter("adminId",String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("adminName", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("adminEmail", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("adminPassword", String.class, ParameterMode.IN)
//				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
//		
//		
//		query.setParameter("adminId", adminInsertDto.getAdminId() );
//		query.setParameter("adminName", adminInsertDto.getAdminName());
//		query.setParameter("adminEmail", adminInsertDto.getAdminEmail());
//		query.setParameter("adminPassword", adminInsertDto.getAdminPassword());
//		
//		try{
//          query.execute();
//          return (String) query.getOutputParameterValue("result");
//		}
//		catch(Exception e) {
//			throw new RuntimeException("Admin Updated Failed" , e);
//		}
//
//	}
	
	public Map<String, String> adminLogin(String adminEmail,String adminPassword){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_login")
				.registerStoredProcedureParameter("adminEmail", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("adminPassword", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("adminName", String.class, ParameterMode.OUT);
		
		query.setParameter("adminEmail", adminEmail);
		query.setParameter("adminPassword", adminPassword);
		query.execute();
		
		Map<String, String> result = new HashMap<>();
		
		result.put("result", (String)query.getOutputParameterValue("result"));
		result.put("adminName", (String)query.getOutputParameterValue("adminName"));		
		
		return result;
	}
	
	@SuppressWarnings("unchecked")
	public List<AdminModel> adminGetId(String adminId){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_getId", AdminModel.class)
				.registerStoredProcedureParameter("adminId", String.class, ParameterMode.IN)
				.setParameter("adminId", adminId);
		
		return query.getResultList();			
	}
	
//    @SuppressWarnings("unchecked")
//	public List<AdminModel> adminAll(){
//		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_all", AdminModel.class);
//				
//		return query.getResultList();
//	}
    
//    public String adminDelete(String adminId) {
//    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_delete")
//    			.registerStoredProcedureParameter("adminId", String.class, ParameterMode.IN)
//    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
//    	
//    	query.setParameter("adminId", adminId);
//    	try{
//	          query.execute();
//	          return (String) query.getOutputParameterValue("result");
//			}
//			catch(Exception e) {
//				throw new RuntimeException("Booking Deleted Failed" , e);
//			}
//    }
	
}
