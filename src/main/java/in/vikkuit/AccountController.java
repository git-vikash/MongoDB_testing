package in.vikkuit;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	@Autowired
	private AccountService service;

	@PostMapping
	public ResponseEntity<Account> createAccount(@RequestBody Account account) {
		Account acc = service.createAccount(account);
		return new ResponseEntity<>(acc, HttpStatus.CREATED);

	}

	@GetMapping("/{id}")
	public ResponseEntity<Account> getAccountById(@PathVariable String id) {
		Optional<Account> acc = service.getAccountById(id);
		return acc.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
				.orElseThrow(() -> new AccountNotFoundException("Account not found " + id));
	}

	
	@PutMapping("/{id}")
	public ResponseEntity<Account> updateAccount(@PathVariable String id, @RequestBody Account acc){ 
		Account account=service.getAccountById(id)
				.map(e->{ e.setAccountHolder(acc.getAccountHolder()); 
							e.setAccountNumber(acc.getAccountNumber());
							e.setBalance(acc.getBalance());
							return service.updateAccount(e);
					})
				.orElseThrow(()->new AccountNotFoundException("Account not found with id:"+id));
	  
	  return new ResponseEntity<>(account,HttpStatus.OK); }

	
	  @DeleteMapping("/{id}")
	  public ResponseEntity<Void> deleteAccount(@PathVariable String
	  id){ service.deleteAccount(id); return new
	  ResponseEntity<>(HttpStatus.NO_CONTENT); }
	 

}
