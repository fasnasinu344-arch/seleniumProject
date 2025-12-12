package seleniumJunit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class JunitDemo {
	@Before
	public void envSetup() {
		System.out.println("Browser and url setup");
	}
	@Test
	public void titleVerification() {
		System.out.println("Title verification");
	}
	@Test
	public void currentUrl() {
		System.out.println("current url");
	}
	@Test
	public void pageSource() {
		System.out.println("page source");
	}
	@After
	public void browserclose() {
		System.out.println("close");
	}
}


