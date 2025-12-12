package usingTestNG;
import org.testng.annotations.*;
public class Parameterization {
@Parameters({"V"})
@Test
public void main(String vi) {
	System.out.println("Value="+vi);
	}

}
