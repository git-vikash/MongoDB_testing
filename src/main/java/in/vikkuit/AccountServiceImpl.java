package in.vikkuit;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService{
	
	@Autowired
	private AccountRepo repo;

	@Override
	public Account createAccount(Account acc) {
		return repo.save(acc);
	}

	@Override
	public Optional<Account> getAccountById(String id) {
		return repo.findById(id);
	}

	@Override
	public Account updateAccount(Account account) {
		return repo.save(account);
	}

	@Override
	public void deleteAccount(String id) {
		repo.deleteById(id);
		System.out.println("Account deleted!");
	}

}
