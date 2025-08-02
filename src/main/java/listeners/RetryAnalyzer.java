package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    int retryCount = 0;
    int maxRetries = 1;
    @Override
    public boolean retry(ITestResult result) {
        if(retryCount<maxRetries){
            retryCount++;
            return true;
        }
        return false;
    }
}
