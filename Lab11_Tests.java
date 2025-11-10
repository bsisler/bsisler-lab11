import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.*;
import java.io.*;
import java.net.*;
import java.time.*;

public class Lab11_Tests {
    /*
        Complete the test case below that checks to see that threads A and B have both contributed 100 entries respectively
        to the shared ArrayList when they have both finished running.
    */
    @Test
    public void test1() {
        Lab11_Thread threadA = new Lab11_Thread("A1", 100);
        Lab11_Thread threadB = new Lab11_Thread("B1", 100);
        
        threadA.setData(new ArrayList<>());

        threadA.start();
        threadB.start();

        try {
            threadA.join();
            threadB.join();
        } catch (Exception e) {
            System.out.println("there was something wrong");
            e.printStackTrace();
        }

        ArrayList<String> entries = threadA.getData();
        assertEquals("Threads should have contributed 200 entries", 200, entries.size());

    }

    /*
        Complete the test case below that checks to see if the shared ArrayList has at least 10 entries after 500ms of system time
    */
    @Test
    public void test2() {
        Lab11_Thread threadA = new Lab11_Thread("A2", 500);
        Lab11_Thread threadB = new Lab11_Thread("B2", 500);
        
        threadA.setData(new ArrayList<>());

        threadA.start();
        threadB.start();
        try {
            Thread.sleep(500); 
        } catch (Exception e){
            e.printStackTrace();
        }

        boolean checker = false;
        int size = threadA.getData().size();
        if (size >= 10) {
            checker = true;
        }
        assertEquals("There should be at least 10 entries after 500 milliseconds", true, checker);

    }

    /*
        Complete the test case below that checks to see if thread A finishes adding its 10 entries before thread B was allowed to 
        add anything to the shared ArrayList
    */
    @Test
    public void test3() {
        Lab11_Thread threadA = new Lab11_Thread("A3", 10);
        Lab11_Thread threadB = new Lab11_Thread("B3", 10);
       
        threadA.setData(new ArrayList<>());

        threadA.start();
        
        try {
            threadA.join();
        } catch (Exception e){
            e.printStackTrace();
        }
        
        ArrayList<String> threads = threadA.getData();
        int a3Count = 0;
        for (int i = 0; i < threads.size(); i++) {
            String entry = threads.get(i);
            if (entry.startsWith("A3") == true) {
                a3Count++;
            }
        }

        assertEquals("ThreadA should add 10 entires before ThreadB starts", 10, a3Count);

        threadB.start();
    }
}
