package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("the test starts" + result);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		System.out.println("the test success"+ result);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		System.out.println("the test failed"+ result);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		System.out.println("the test skipped" + result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {

		
	}

	@Override
	public void onStart(ITestContext context) {

		System.out.println("the test starts!" + context);
	}

	@Override
	public void onFinish(ITestContext context) {

		System.out.println("the test finished"+ context);
	}

}
