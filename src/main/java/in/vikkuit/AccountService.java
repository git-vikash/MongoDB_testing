package in.vikkuit;

import java.util.Optional;

public interface AccountService {

	public Account createAccount(Account acc);
	
	public Optional<Account> getAccountById(String id);
	
	public Account updateAccount(Account account);
	
	public void deleteAccount(String id);
}
