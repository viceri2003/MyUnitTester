import java.lang.reflect.Method;
import java.util.*;

public class TestRunner {
    public TestResult runTests(String className, OutputPublisher publisher){
        TestResult result = new TestResult();

        try {
            Class<?> testClass = Class.forName(className);
            if (!isValidTestClass(testClass)) {
                System.err.println("Error: Class does not implement se.umu.cs.unittest.TestClass");
                return result;
            }
            Object testInstance;
            testInstance = testClass.getDeclaredConstructors() ;


        }
    }

    private boolean isValidTestClass(Class<?> clazz) {
        try {
            Class<?> testClassInterface = Class.forName("se.umu.cs.unittest.TestClass");
            return testClassInterface.isAssignableFrom(clazz);
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    private Method findMethod(Class<?> clazz, String methodName) {
        try {
            return clazz.getMethod(methodName);
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private List<Method> findTestMethods(Class<?> clazz) {
        List<Method> testMethods = new ArrayList<>();
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            if (isTestMethod(method)) {
                testMethods.add(method);
            }
        }

        return testMethods;
    }
    private boolean isTestMethod(Method method) {
        return method.getName().startsWith("test") &&
                method.getParameterCount() == 0 &&
                method.getReturnType() == boolean.class &&
                Modifier.isPublic(method.getModifiers());
    }

    private void runSingletest(Object testInstance, Method testMethod, Method setUpMethod, Method tearDownMethod, TestResult result, OutputPublisher publisher) {

        String methodName = testMethod.getName();
        publisher.publish("Running test method: " + methodName);

        try{
            if(setUpMethod != null) {
                setUpMethod.invoke(testInstance);
            }

            boolean testResult = (boolean) testMethod.invoke(testInstance);

            if(testResult){
                publisher.publish("PASSED\n");
            }else{
                publisher.publish("FAILED\n");
            }
        }catch (Exception e){
            Throwable cause = e.getCause() != null ? e.getCause() : e;
            publisher.publish("ERROR: " + cause.getClass().getSimpleName() + "\n");
        }finally {
            try{
                if (tearDownMethod != null) {
                    tearDownMethod.invoke(testInstance);
                }
            }catch (Exception e){
                publisher.publish("WARNING: tearDown threw exception: " + e.getClass().getSimpleName() + "\n");
            }
        }
    }



}

