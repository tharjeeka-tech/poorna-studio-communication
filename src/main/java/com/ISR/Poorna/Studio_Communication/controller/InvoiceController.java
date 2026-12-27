package com.ISR.Poorna.Studio_Communication.controller;



import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ISR.Poorna.Studio_Communication.dto.InvoiceGetIdDto;
import com.ISR.Poorna.Studio_Communication.dto.InvoiceInsertDto;
import com.ISR.Poorna.Studio_Communication.model.InvoiceModel;
import com.ISR.Poorna.Studio_Communication.repository.InvoiceRepository;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class InvoiceController {
	
	@Autowired
	private InvoiceRepository invoiceRepository;
	
	@GetMapping("/invoice")
	public String Invoice(Model model) {
		model.addAttribute("insertDto", new InvoiceInsertDto());
		return "Invoice";
	}
	
	@PostMapping("/invoiceAdd")
    public String invoiceAdd(Model model,
    		@Valid @ModelAttribute("insertDto") InvoiceInsertDto insertDto,
    		BindingResult result) {
		
		if(result.hasErrors()) {
			return "Invoice";
		}
		
		String res= invoiceRepository.invoiceInsert(insertDto.getInvoiceId(),
													insertDto.getBookingId(), 
													insertDto.getBasicAmount(), 
													insertDto.getDiscountPercent(),
													insertDto.getInvoiceDate());
		
		model.addAttribute("res",res);
		model.addAttribute("insertDto", new InvoiceInsertDto());
    	return "Invoice";
    }
	
	@GetMapping("/invoiceReset")
	public String invoiceReset(Model model) {
		model.addAttribute("getDto", new InvoiceGetIdDto());
		model.addAttribute("updateDto", new InvoiceInsertDto());
		model.addAttribute("deleteDto", new InvoiceGetIdDto());
		return "InvoiceReset";
	}
	
	@PostMapping("/invoiceSearch")
	public String invoiceSearch(Model model,
			@Valid @ModelAttribute("getDto") InvoiceGetIdDto getDto,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
		    model.addAttribute("updateDto", new InvoiceInsertDto());
		    model.addAttribute("deleteDto", new InvoiceGetIdDto());
		    return "InvoiceReset";
		}
		
		List<InvoiceModel> invoices = invoiceRepository.invoiceGetId(getDto.getInvoiceId());
		
		   if(invoices == null ||invoices.isEmpty()) {
			   redirectAttributes.addFlashAttribute("res", "This id is not found");
		       return "redirect:/invoiceReset";
		   }
		   
		   InvoiceModel invoice = invoices.get(0);
		   
		   InvoiceInsertDto updateDto = new InvoiceInsertDto();
		   updateDto.setInvoiceId(invoice.getInvoiceId());
		   updateDto.setBookingId(invoice.getBookingId());
		   updateDto.setBasicAmount(invoice.getBasicAmount());
		   updateDto.setDiscountPercent(invoice.getDiscountPercent());
		   updateDto.setInvoiceDate(invoice.getInvoiceDate());
		
		    model.addAttribute("updateDto", updateDto);
		    model.addAttribute("getDto", new InvoiceGetIdDto());
		    model.addAttribute("deleteDto", new InvoiceGetIdDto());
		    model.addAttribute("res", "Data loaded successfully");
		return "InvoiceReset";
	}
	
	@PostMapping("/invoiceUpdate")
	public String invoiceUpdate(Model model,
			@Valid @ModelAttribute("updateDto") InvoiceInsertDto updateDto,
			BindingResult result,RedirectAttributes redirectAttributes ) {
		
		if(result.hasErrors()) {		
			model.addAttribute("getDto", new InvoiceGetIdDto());
			model.addAttribute("deleteDto", new InvoiceGetIdDto());
			return "InvoiceReset";
		}
		
		try {
			String res= invoiceRepository.invoiceUpdate(updateDto);
			 redirectAttributes.addFlashAttribute("res", res);
			 redirectAttributes.addFlashAttribute("updateDto", new InvoiceInsertDto());
			  return "redirect:/invoiceReset";
		}
		catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("res", "Update failed.");
			model.addAttribute("updateDto", updateDto);
		}
		model.addAttribute("getDto", new InvoiceGetIdDto());
		model.addAttribute("deleteDto", new InvoiceGetIdDto());
		return "InvoiceReset";
	}
	
	@PostMapping("/invoiceDelete")
	public String invoiceDelete(Model model,
			@Valid @ModelAttribute("deleteDto") InvoiceGetIdDto deleteDto,
			BindingResult result, RedirectAttributes redirectAttributes ) {
		
		
		if(result.hasErrors()) {
			model.addAttribute("getDto", new InvoiceGetIdDto());
			model.addAttribute("updateDto", new InvoiceInsertDto());
			return "InvoiceReset";
		}
		
		try {
			String res= invoiceRepository.invoiceDelete(deleteDto.getInvoiceId());
			redirectAttributes.addFlashAttribute("res",res);
			 redirectAttributes.addFlashAttribute("deleteDto", new InvoiceGetIdDto());
			  return "redirect:/invoiceReset";			
		}
		catch(Exception e) {
			e.printStackTrace();
	        model.addAttribute("res", "Delete failed.");
	        model.addAttribute("getDto", new InvoiceGetIdDto());
	        model.addAttribute("updateDto", new InvoiceInsertDto());
	        model.addAttribute("deleteDto", deleteDto);
	        return "InvoiceReset";
		}
	}
	
	
	/* ==========PDF generate =========== */
	
	@GetMapping("/invoicePDF")
	public String invoicePDF(Model model) {
		List<InvoiceModel> invoiceList = invoiceRepository.getAllInvoice();
		model.addAttribute("invoiceList", invoiceList);		
		return "InvoicePDF";
	}
	
	@GetMapping("/invoicePdf/{invoiceId}")
	public void invoicePdf(@PathVariable("invoiceId") String invoiceId,
	                       HttpServletResponse response) throws Exception {

	    InvoiceModel invoice = invoiceRepository.getInvoiceById(invoiceId);

	    if (invoice == null) {
	        throw new RuntimeException("Invoice not found: " + invoiceId);
	    }

	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition",
	            "attachment; filename=invoice.pdf");

	    Document document = new Document(PageSize.A5);
	    PdfWriter.getInstance(document, response.getOutputStream());

	    document.open();
        
		/* title */
	    Font titleFont = new Font( Font.FontFamily.HELVETICA, 22, Font.BOLD);
	    Paragraph title = new Paragraph("POORNA STUDIO",titleFont);
	    title.setAlignment(Element.ALIGN_CENTER);
	    document.add(title);
	    Paragraph subTitle = new Paragraph("Making Every Moment Memorable");
	    subTitle.setAlignment(Element.ALIGN_CENTER);
	    document.add(subTitle);
	    document.add(new Paragraph(" "));	    
	

	    // ===== INVOICE INFORMATION =====
	    PdfPTable infoTable = new PdfPTable(2);
	    infoTable.setWidthPercentage(100);

	    PdfPCell leftCell = new PdfPCell();
	    leftCell.setBorder(Rectangle.NO_BORDER);
	    leftCell.addElement(new Paragraph("Invoice To"));
	    leftCell.addElement(new Paragraph("Booking ID : "
	            + invoice.getBookingId()));

	    PdfPCell rightCell = new PdfPCell();
	    rightCell.setBorder(Rectangle.NO_BORDER);
	    rightCell.addElement(new Paragraph("Invoice No : "
	            + invoice.getInvoiceId()));
	    rightCell.addElement(new Paragraph("Date : "
	            + invoice.getInvoiceDate()));

	    infoTable.addCell(leftCell);
	    infoTable.addCell(rightCell);

	    document.add(infoTable);

	    document.add(new Paragraph(" "));

	    // ===== SERVICE TABLE =====
	    PdfPTable serviceTable = new PdfPTable(4);
	    serviceTable.setWidthPercentage(100);

	    serviceTable.addCell("SERVICE");
	    serviceTable.addCell("QTY");
	    serviceTable.addCell("PRICE");
	    serviceTable.addCell("TOTAL");

	    serviceTable.addCell("Event Package");
	    serviceTable.addCell("1");
	    serviceTable.addCell(invoice.getBasicAmount().toString());
	    serviceTable.addCell(invoice.getBasicAmount().toString());

	    document.add(serviceTable);

	    document.add(new Paragraph(" "));

	    // ===== AMOUNT SUMMARY =====
	    BigDecimal discountAmount = invoice.getBasicAmount()
	            .multiply(invoice.getDiscountPercent())
	            .divide(new BigDecimal("100"));

	    PdfPTable amountTable = new PdfPTable(2);
	    amountTable.setWidthPercentage(45);
	    amountTable.setHorizontalAlignment(Element.ALIGN_RIGHT);

	    amountTable.addCell("Basic Amount");
	    amountTable.addCell(invoice.getBasicAmount().toString());

	    amountTable.addCell("Discount (%)");
	    amountTable.addCell(invoice.getDiscountPercent() + "%");

	    amountTable.addCell("Discount Amount");
	    amountTable.addCell(discountAmount.toString());

	    amountTable.addCell("Net Amount");
	    amountTable.addCell(invoice.getNetAmount().toString());

	    document.add(amountTable);

	    document.add(new Paragraph(" "));
	    document.add(new Paragraph(" "));

	    // ===== FOOTER =====
	    Paragraph thanks =new Paragraph("Thank You For Choosing Poorna Studio");

	    thanks.setAlignment(Element.ALIGN_CENTER);
	    document.add(thanks);
	    document.add(new Paragraph(" "));

	    Paragraph sign = new Paragraph("Authorized Signature");
	    sign.setAlignment(Element.ALIGN_RIGHT);
	    document.add(sign);
	    document.close();
	}
}






