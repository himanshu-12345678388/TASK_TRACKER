import java.util.*;
import java.io.*;

class Data implements Serializable{
    Integer task_count = null;

    // method to store task_count data in data.txt file so everytime task_count does not start from one
    void  set_data(Integer task_count) throws Exception{
        try{
            Object FileOutputStream;
            FileOutputStream fos =new FileOutputStream("data.txt");
            ObjectOutputStream oss =new ObjectOutputStream(fos);

            oss.writeObject(task_count);
            oss.flush();
            oss.close();
        }

        catch(IOException e){
            System.out.println("Exception during serialization:"+ e);
            System.exit(0);
        }

    }

    int get_data() throws Exception{

        try {


            FileInputStream fis = new FileInputStream("data.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);

            task_count = (Integer) ois.readObject();
            ois.close();

        }

        catch (FileNotFoundException e){
            return 1;
        }

        catch (Exception e){
            System.out.println("Exception during deserialization:"+e);
            System.exit(0);
        }

        return this.task_count;
    }

}


public class Main {

    public static Integer task_count = 1;
     static Scanner sc2=new Scanner(System.in);
     private static boolean  isFirstCall = true;

        static int add()  throws Exception {


            Data dat = new Data();

            //checking if files exists is empty
            File f = new File("/home/dev_himanshu/IdeaProjects/TASK TRACKER/data.json");

            if (isFirstCall) {
                task_count = dat.get_data();    //getting the value of task_count+1 where it stopped
                isFirstCall = false;
            }
            //to store old data in ram
            HashMap<Integer,String> map=new HashMap<>();


            try {
                if (f.exists() && f.length() == 0) {

                    System.out.println("The file is empty.");
                    task_count = 1;
                }
                else {
                    BufferedReader br = new BufferedReader(new FileReader("/home/dev_himanshu/IdeaProjects/TASK TRACKER/data.json"));
                    String json = "";
                    String line;
                    while ((line = br.readLine()) != null) {
                        json += line;
                    }

                    //removing brace and quotes
                    json = json.replace("{", "")
                            .replace("}", "")
                            .replace("=", ":");

                    //split key value pairs
                    String[] pairs = json.split(",");

                    for (String pair : pairs) {
                        String[] keyValue = pair.split(":");
                        int key = Integer.parseInt(keyValue[0].trim());
                        String value = keyValue[1].trim();

                        map.put(key, value);
                    }
                    br.close();
                }

            }

            catch(FileNotFoundException e){
                System.out.println("file does not exist:"+e);
                        System.exit(0);
            }

            
            System.out.println("ENTER THE TASK:");
            String task= sc2.nextLine();

            map.put(task_count,task);
            task_count++;

            dat.set_data(task_count);

            FileWriter fr=new FileWriter("/home/dev_himanshu/IdeaProjects/TASK TRACKER/data.json");

            fr.write(String.valueOf(map));
            fr.close();

        return 1;
        }


        static int delete() throws Exception{
            System.out.println("ENTER THE TASK NUMBER TO DELETE:");
            int del_key=sc2.nextInt();

            HashMap<Integer, String> map=new HashMap<>();
            BufferedReader br =new BufferedReader(new FileReader("/home/dev_himanshu/IdeaProjects/TASK TRACKER/data.json"));

            String json="";
            String line;
            while((line =br.readLine())!=null){
                json += line;
            }



            //remove brace and quotes
            json=json.replace("{","")
                            .replace("}","")
                                    .replace("=",":");

            //split key value pairs
            String[] pairs=json.split(",");

            for(String pair:pairs){
                String[] keyValue=pair.split(":");
                int  key = Integer.parseInt(keyValue[0].trim());
                String value =keyValue[1].trim();

                map.put(key,value);
            }
            System.out.println(map);
            br.close();

            //removing the actual data
            map.remove(del_key);

            FileWriter fw=new FileWriter("/home/dev_himanshu/IdeaProjects/TASK TRACKER/data.json",false);

            fw.write(String.valueOf(map));


            fw.close();
            return 1;
        }

        static int list() throws Exception{

            BufferedReader br=new BufferedReader(new FileReader("/home/dev_himanshu/IdeaProjects/TASK TRACKER/data.json"));

            String line="";
            while((line= br.readLine())!=null){
                System.out.println(line);
            }

            br.close();
            return 1;
        }


    public static void main(String[] args) throws Exception{

        //showing all the options
        System.out.println("1.ADD TASK");
        System.out.println("2.REMOVE TASK");
        System.out.println("3.UPDATE TASKS");
        System.out.println("4.MARKS AS DONE");
        System.out.println("5.LIST ALL COMPLETED TASKS");
        System.out.println("6.LIST TASKS NOT COMPLETED");
        System.out.println("7.LIST TASKS IN PROGRESS");
        System.out.println("8.EXIT");

        Scanner sc=new Scanner(System.in);


    while(true) {
        //asking user for choice to perform
        System.out.println("ENTER YOUR CHOICE(1 to 8):");
        int choice = 0;
            choice = sc.nextInt();

        switch (choice) {
            case 1:
                //add method
                int result = add();
                if (result == 1)
                    System.out.println("addition successfull");
                break;
            case 2:
                //delete method
                int result2 = delete();
                if (result2 == 1)
                    System.out.println("task deleted successfully!!");
                break;
            case 3:
                //update function
                break;
            case 4:
                //done function
                break;
            case 5:
                //list all the task
                int result5 = list();
                if(result5==1)
                    System.out.println("successfull");
                break;
            case 6:
                //list uncompleted tasks
                break;
            case 7:
                //tasks in progress
                break;
            case 8:
                System.exit(0);
                break;
            default:
                System.out.println("wrong input!! Try gain.");


        }
    }


    }
}



