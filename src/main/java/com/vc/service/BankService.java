package com.vc.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vc.entity.CustomerAccountDetails;
import com.vc.repository.BankRepository;
@Service
public class BankService {
	@Autowired
	private BankRepository rep;
	//insert 
	public CustomerAccountDetails insertDet(CustomerAccountDetails cus) {
		 CustomerAccountDetails save = rep.save(cus);
		return save;
	}
	
	//view all
	public List<CustomerAccountDetails> viewAll() {
		List<CustomerAccountDetails> all = rep.findAll();
		return all;
	}
		
	// view  single acc data
	public Optional<CustomerAccountDetails> getAccdata(long accno) {
		Optional<CustomerAccountDetails> byId = rep.findById(accno);
		if(byId.isPresent()) {
			return byId;
		}
		else {
			throw new RuntimeException();
		}
	}
	//deposit to accid
	public CustomerAccountDetails deposit(long accid,double accbal) {
		Optional<CustomerAccountDetails> byId = rep.findById(accid);
		if(byId.isPresent()) {
			CustomerAccountDetails cusDetails = byId.get();
			cusDetails.setAccbal(cusDetails.getAccbal()+accbal);
			
			CustomerAccountDetails save = rep.save(cusDetails);
			return save;
		}
		else {
			throw new RuntimeException();
		}
	}
	//withdraw
	public CustomerAccountDetails withdrawbyid(long accid, double accbal) {
		Optional<CustomerAccountDetails> byId = rep.findById(accid);
		if(byId.isPresent()) {
			CustomerAccountDetails cusdel = byId.get();
			cusdel.setAccbal(cusdel.getAccbal()-accbal);
			
			CustomerAccountDetails save = rep.save(cusdel);
			return save;
		}
		else {
			throw new RuntimeException();
		}
	}
	// delete account by id
	public void deleteId(long accid) {
		rep.deleteById(accid);
	}
	
	// delete all 
	public void deleteAll() {
		rep.deleteAll();
	}
}
