import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class lab13Test 
{
    lab13 lab;
	Integer[] expectedResult1;
	Integer[] expectedResult2;
	Integer[] expectedResult3;
	String inputFilename = "lab13_input_data.txt";
	String expectedResultsFilename = "lab13_expected_results.txt";

    @BeforeAll 
    static void setUpBeforeClass() throws Exception
    {

    }

	@BeforeEach
	void setUp() throws Exception 
	{
		// instantiate an instance of lab13
		lab = new lab13();
		
		// read the input values and populate the ArrayList<Integer> in the lab13 class
		lab.readData(inputFilename);
		
		// testData.get(0) has the expected results for getResult1()
		// testData.get(1) has the expected results for getResult2()
		// testData.get(2) has the expected results for getResult3()
		ArrayList<ArrayList<Integer>> testData = new ArrayList<>();
		for( int i = 0; i < 3; i++ )
		{
			testData.add(new ArrayList<Integer>());
		}
		
		try
		{
			System.out.println("reading " + expectedResultsFilename);
			java.io.BufferedReader input = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(expectedResultsFilename)));
			for( int i = 0; i < testData.size(); i++ )
			{
				ArrayList<Integer> currentTestData = testData.get(i); 
				String inn;
				input.readLine();
				while( (inn = input.readLine()) != null )
				{
					if( inn.length() > 0 )
					{
						currentTestData.add(Integer.valueOf(inn));
					}
					else
					{
						break;
					}
				}
				testData.set(i, currentTestData);
				System.out.println("testData.get(" + i + ").size() = " + testData.get(i).size());
			}
			input.close();
			
			expectedResult1 = testData.get(0).toArray(new Integer[0]);
			
			expectedResult2 = testData.get(1).toArray(new Integer[0]);
			
			expectedResult3 = testData.get(2).toArray(new Integer[0]);
		}
		catch(Exception e)
		{
			System.out.println(e.toString());
			System.exit(0);
		}		
	}   

    @Test 
    void testGetTotalCount()
    {
        long expectedResultGetTotalCount = 1000;
        assertEquals(expectedResultGetTotalCount, lab.getTotalCount());
    }

    @Test 
    void testGetOddCount()
    {
        long expectedResultGetOddCount = 507;
        assertEquals(expectedResultGetOddCount, lab.getOddCount());
    }

    @Test 
    void testGetEvenCount()
    {
        long expectedResultGetEvenCount = 493;
        assertEquals(expectedResultGetEvenCount, lab.getEvenCount());
    }

    @Test 
    void testGetDistinctGreaterThanFiveCount()
    {
       long expectedResultGetDistinctGreaterThanFiveCount = 94;
        assertEquals(expectedResultGetDistinctGreaterThanFiveCount, lab.getDistinctGreaterThanFiveCount()); 
    }

    @Test 
    void testGetResult1()
    {
        assertArrayEquals(expectedResult1, lab.getResult1());
    }

    @Test 
    void testGetResult2()
    {
        assertArrayEquals(expectedResult2, lab.getResult2());
    }

    @Test 
    void testGetResult3()
    {
      assertArrayEquals(expectedResult3, lab.getResult3());  
    }
}

