import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.util.StringTokenizer;

class lab13
{
    ArrayList<Integer> data = new ArrayList<>();
    
    public void readData(String filename)
    {
        try
        {
            BufferedReader input = new BufferedReader(new InputStreamReader(new FileInputStream(filename)));
            String inn;

            while((inn = input.readLine()) != null)
            {
                StringTokenizer st = new StringTokenizer(inn.trim());
                
                while(st.hasMoreTokens())
                {
                    String token = st.nextToken().trim();
                    data.add(Integer.parseInt(token));
                }
            }
            input.close();
        }
        catch(Exception e)
        {
            System.out.println(e.toString());
            System.exit(0);
        }
    }

    public long getTotalCount()
    {
        return data.stream().count();
    }

    public long getOddCount()
    {
        return data.stream().filter(x -> x % 2 != 0).count();
    }

    public long getEvenCount()
    {
        return data.stream().filter(x -> x % 2 == 0).count();
    }

    public long getDistinctGreaterThanFiveCount()
    {
        return data.stream().distinct().filter(x -> x > 5).count();
    }

    public Integer[] getResult1()
    {
        return data.stream().filter(x -> x % 2 == 0).filter(x -> x > 5).filter(x -> x < 50).sorted().toArray(Integer[] ::new);
    }

    public Integer[] getResult2()
    {
        return data.stream().limit(50).map(x -> x * x).map(x -> x * 3).toArray(Integer[] ::new);
    }

    public Integer[] getResult3()
    {
        return data.stream().filter(x -> x % 2 != 0).map(x -> x * 2).sorted().skip(20).distinct().toArray(Integer[] ::new);
    }
}