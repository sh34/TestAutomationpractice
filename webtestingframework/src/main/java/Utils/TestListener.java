package Utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
            "SKIPPED : " + result.getName());

        if(result.getThrowable() != null) {

            System.out.println(
                "REASON : "
                + result.getThrowable().getMessage());
        }
    }
}