public class DataBaseConnection
{
    private static DataBaseConnection instance;
    private DataBaseConnection(){}

    public static DataBaseConnection getInstance()
    {
        if (instance == null)
        {
            instance = new DataBaseConnection();
        }

        return instance;
    }

}
