import javax.swing.*;
import java.util.*;

public class TestWorker extends SwingWorker<TestResult, String> {
    private String className;

    public TestWorker(String className) {
        this.className = className;
    }

    @Override
    protected TestResult doInBackground(){

    }

    @Override
    protected void done(){

    }

    @Override
    protected void process(List<String> chunks){

    }

}



