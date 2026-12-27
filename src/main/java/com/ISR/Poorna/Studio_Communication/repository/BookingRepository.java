package com.ISR.Poorna.Studio_Communication.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import com.ISR.Poorna.Studio_Communication.dto.BookingInsertDto;
import com.ISR.Poorna.Studio_Communication.model.BookingModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class BookingRepository {
	
	@PersistenceContext
	private EntityManager  entityManager;
	
	public String bookingInsert(String bookingId,String customerId,String serviceId,String bookingDate,
			String eventDate,String bookingStatus) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_insert")
				.registerStoredProcedureParameter("bookingId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("serviceId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("bookingDate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("eventDate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("bookingStatus", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("bookingId", bookingId);
		query.setParameter("customerId", customerId);
		query.setParameter("serviceId", serviceId);
		query.setParameter("bookingDate", bookingDate);
		query.setParameter("eventDate", eventDate);
		query.setParameter("bookingStatus", bookingStatus);
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Booking Inserted Failed" , e);
			}
	}
	
	public String bookingUpdate(BookingInsertDto bookingInsertDto) {

		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_update")
				.registerStoredProcedureParameter("bookingId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("customerId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("serviceId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("bookingDate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("eventDate", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("bookingStatus", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("bookingId", bookingInsertDto.getBookingId());
		query.setParameter("customerId", bookingInsertDto.getCustomerId());
		query.setParameter("serviceId", bookingInsertDto.getServiceId());
		query.setParameter("bookingDate", bookingInsertDto.getBookingDate());
		query.setParameter("eventDate", bookingInsertDto.getEventDate());
		query.setParameter("bookingStatus", bookingInsertDto.getBookingStatus());
		
		try{
	          query.execute();
	          return (String) query.getOutputParameterValue("result");
			}
			catch(Exception e) {
				throw new RuntimeException("Booking Update Failed" , e);
			}
	}
	@SuppressWarnings("unchecked")
	public List<BookingModel> bookingGetId(String bookingId){
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_getId",BookingModel.class )
				.registerStoredProcedureParameter("bookingId", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
				.setParameter("bookingId",bookingId);
		  List<BookingModel> list = query.getResultList();
		    String result = (String) query.getOutputParameterValue("result"); 
		    System.out.println(result); 
		    return list;
				
	}
	
	 public String bookingDelete(String bookingId) {
	    	StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_booking_delete")
	    			.registerStoredProcedureParameter("bookingId", String.class, ParameterMode.IN)
	    			.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);	    	
	    	query.setParameter("bookingId", bookingId);

			try{
		          query.execute();
		          return (String) query.getOutputParameterValue("result");
				}
				catch(Exception e) {
					throw new RuntimeException("Booking Deleted Failed" , e);
				}
	    }
	 
	 @SuppressWarnings("unchecked")
		public List<BookingModel> bookingAll(){
			StoredProcedureQuery query=entityManager.createStoredProcedureQuery("sp_booking_all", BookingModel.class);
					
			return query.getResultList();
		}
	 
	 
	 public BookingModel bookingPending(String bookingId) {

		    List<BookingModel> list = entityManager.createQuery(
		                "SELECT b FROM BookingModel b WHERE b.bookingId = :bookingId AND b.bookingStatus = :status",
		                BookingModel.class)
		            .setParameter("bookingId", bookingId)
		            .setParameter("status", "Pending")
		            .getResultList();

		    if (list.isEmpty()) {
		        return null;
		    } else {
		        return list.get(0);
		    }
		}
}
