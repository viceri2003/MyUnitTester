import java.lang.reflect.Method;
import java.util.*;
public class TestResult {
    private MyInt passed;
    private MyInt failed;

    public TestResult() {
        this.passed = new MyInt();
        this.failed = new MyInt();
    }

    public void testPassed(){
        this.passed.increment();
    }

    public void testFailed(){
        this.failed.increment();
    }

    public boolean hasPassed(){
        if(passed.value() != 0){
            return true;
        }else if (failed.value() != 0){
            return false;
        }
        return  false;
    }



}
