package bg.tu.pp.semaphors.implementation;

import org.junit.Test;
import static org.junit.Assert.*;

public class CustomSemaphoreTest {

    @Test
    public void testConstructorWithLimit() {
        CustomSemaphore semaphore = new CustomSemaphore(5);
        assertNotNull(semaphore);
    }

    @Test
    public void testAcquireReleaseBasic() throws InterruptedException {
        CustomSemaphore semaphore = new CustomSemaphore(2);
        
        // First acquire should succeed - count=1
        semaphore.acquire();
        
        // Release should work - count=0
        semaphore.release();
    }

    @Test
    public void testMultipleAcquireAndRelease() throws InterruptedException {
        CustomSemaphore semaphore = new CustomSemaphore(5);
        
        // Acquire 3 times (less than limit of 5)
        semaphore.acquire();
        semaphore.acquire();
        semaphore.acquire();
        
        // Release all 3
        semaphore.release();
        semaphore.release();
        semaphore.release();
    }
}