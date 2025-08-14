package Task;

//import org.testng.Assert;
import org.junit.Assert;
import org.junit.Test;
//import org.testng.annotations.Test;

public class TestTask1{

    @Test
    public void tc01(){
        Assert.assertFalse(Task1.solution(("asd")));
    }
    @Test
    public void tc02(){
        Assert.assertTrue(Task1.solution(("a")));
    }
}
