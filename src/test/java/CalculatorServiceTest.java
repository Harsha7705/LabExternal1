import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserValidationTest {
	@Test
	public void testCase1()
	{
		UserValidation uv=new UserValidation();
		Assertions.assertEquals(true,uv.check("Harsha", "Harsha@7705"));
	}

}
