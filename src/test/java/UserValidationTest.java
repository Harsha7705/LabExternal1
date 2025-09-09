
public class UserValidationTest {
	@Test
	public void testCase1()
	{
		UserValidation uv=new UserValidation();
		Assertions.assertEquals(true,uv.check("srinu", "srinu@123"));
	}

}
