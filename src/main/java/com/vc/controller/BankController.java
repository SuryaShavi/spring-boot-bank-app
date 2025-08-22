package com.vc.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.vc.entity.CustomerAccountDetails;
import com.vc.service.BankService;
@RestController
@RequestMapping("/mybank")
public class BankController {
	@Autowired
	private BankService ser;
	@GetMapping("/welcome")
	public String homePage() {
		return"Welcome to bank";
	}
	
	//insert web service
	@PostMapping("/insert")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<CustomerAccountDetails> CInsert(@RequestBody CustomerAccountDetails cus) {
		CustomerAccountDetails insertDet = ser.insertDet(cus);
		return ResponseEntity.ok(insertDet);
	}
	
	//view all
	@GetMapping("/viewall")
	@PreAuthorize("hasRole('ADMIN')")
	public  List<CustomerAccountDetails> CViewAll() {
		List<CustomerAccountDetails> viewAll = ser.viewAll();
		return viewAll;
	}
	//view byid
	@GetMapping("/viewbyid/{accno}")
	@PreAuthorize("hasRole('CUSTOMER')")
	public Optional<CustomerAccountDetails> viewByid(@PathVariable long accno) {
		Optional<CustomerAccountDetails> accdata = ser.getAccdata(accno);
		return accdata;
	}
	//deposit balance
	@PutMapping("deposit/{accid}/{accbal}")
	@PreAuthorize("hasRole('CUSTOMER')")
	public CustomerAccountDetails deposittoid(@PathVariable long accid,@PathVariable double accbal) {
		 CustomerAccountDetails deposit = ser.deposit(accid, accbal);
		return deposit;
	}
	//withdraw balance
	@PutMapping("/withdraw/{accid}/{accbal}")
	@PreAuthorize("hasRole('CUSTOMER')")
	public CustomerAccountDetails withdraw(@PathVariable long accid,@PathVariable double accbal) {
		CustomerAccountDetails withdrawbyid = ser.withdrawbyid(accid, accbal);
		return withdrawbyid;
	}
	// delete customer account RestApi
	@DeleteMapping("/deleteid/{accid}")
	@PreAuthorize("hasRole('ADMIN')")
	public void CDeleteId(@PathVariable long accid) {
		ser.deleteId(accid);
	}
	// delete all
	@DeleteMapping("/deleteall")
	@PreAuthorize("hasRole('ADMIN')")
	public void deleteAll() {
		ser.deleteAll();
	}
}
