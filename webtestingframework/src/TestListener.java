package Utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println("SKIPPED TEST : "
                + result.getName());

        if(result.getThrowable() != null) {

            System.out.println("SKIP REASON : "
                    + result.getThrowable().getMessage());

            result.getThrowable().printStackTrace();
        }
    }
}