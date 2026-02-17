/* A program that gets task names from the user and stores them with their priority
*it allows you to add new tasks
*remove tasks
*change an old tasks priority
*search for an task
*view all tasks
*all case insensetice
*/
/*Asmin Deniz Kılıçoğlu
 * 19.11.2025
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Lab06_Q2 {

    static String taskNames[];
    static Integer priorities[];
    static ArrayList<String> taskList= new ArrayList<>();
    static ArrayList<Integer> priorityList= new ArrayList<>();

    //a count method that counts how many items are there in an array
    public static int count()
    {
        int count =0;
        for(int i = 0; i<taskNames.length;i++)
        {
            if(taskNames[i] != null)
            {
                count ++;
            }
        }
        return count;
    }

    //a method to know if the arrays have the given string
    public static boolean arrayContains(String name)//an helper method to check if the array contains the task
    {
        if(taskList.size()!=0 )
        {
            for(int i =0; i< taskList.size();i++)
            {
                if(taskList.get(i).toLowerCase().equals(name.toLowerCase()))//to make case insensitive
                {
                 return true;
            }
           
        }
    }
        for(int i = 0; i< taskNames.length; i++)
        { 
            if(taskNames[i] != null && taskNames[i].toLowerCase().equals(name.toLowerCase()))//to make case insensitive
            {
                return true;
            }
        }
        return false;
    }

    //a method to find the given name's and priority's index
    public static int priorityindexfind(String name)   
    {
        
        if(taskList.size()!=0)
               for(int i =0; i< taskList.size();i++)
            {
                if(taskList.get(i).toLowerCase().equals(name.toLowerCase()))//to make case insensitive
                {
                 return i;
            }
           
        }
        
        else
        {
            for(int i = 0; i<taskNames.length; i++)
            {
                if(taskNames[i].toLowerCase().equals(name.toLowerCase()))// to make case insensitive
                {
                    return i;
                }
            }
        }
        return 0;   
    }

    //a method that checks if the arrays are empty
    public static boolean ifitsempty()//
    {
        if(taskList.size()!=0)//to make it more tidy
        {
            if(taskList.size()==0)
            {
                return true;
            }
        }
        else{
            if(taskNames[0]==null)
            {
                return true;
            }
        }
        return false;
    }

    //a method that returns old priority for us to know current priority
    public static int oldPriority(String name)
    {
        int ind = priorityindexfind(name);
         if(taskList.size()!=0)
                {
                    return priorityList.get(ind);
                }
        else
        {  
        return priorities[ind];
        }
            
        
    }

    //a method to add new tasks in the array
    public static void  addTask(String name, int priority)
    {
        int size = count();//checks the size to add something nwe
        if(taskList.size()!=0)
        {
            taskList.add(name);
            priorityList.add(priority);
        }
        else
        {
            taskNames[size] = name;
            priorities[size] = priority;
        }
        System.out.println("Task added successfully!");
    }    

    //a method that removes a task from tge array
    public static void removeTask(String name)
    {
        int ind = priorityindexfind(name);
        if(!arrayContains(name))
        {
            System.out.println("Task not found!");
        }
        else if(taskList.size()!=0)
        {
            taskList.remove(ind);
            priorityList.remove(ind);
            System.out.println("Task removed succesfully!");
        }
        else
        { 
        for (int i = 0; i < taskNames.length; i++) {
            int capacity=count();
            if (taskNames[i]!= null &&taskNames[i].toLowerCase().equals(name.toLowerCase())) { 
                
                for (int j = i + 1; j < count(); j++) { // shift remaining up by 1 position to remove the end
                    taskNames[j-1] = taskNames[j];
                    priorities[j-1] = priorities[j];
                }
                 
                if(capacity>0){
                taskNames[capacity-1]=null;
                priorities[capacity-1]=null;
                }//to remove completely
                System.out.println("Task removed succesfully!");
                
            }
        }
        }
    }

    // a method that updates a task's priority
    public static void  updateTaskPriority(String name, int newPriority)
    {
        if(taskList.size()!=0)
        {
            priorityList.set(priorityindexfind(name),newPriority);
        }
        else
        {
            priorities[priorityindexfind(name)]=newPriority;
        }
        System.out.println("Priority updated.");
    }

    //a method that checks if the task list have that array
    public static void  searchTask(String name)
    {
        
        if(arrayContains(name))
        {
            System.out.print("Task found. Priority: ");
            int i = priorityindexfind(name);
            if(taskList.size()!=0)
            {
                System.out.println(priorityList.get(i));
            }
            else 
            {
                System.out.println(priorities[i]);
            }
        }
        else
        {
            System.out.println("Task not found");
        }
    }

    //prints all current tasks on the terminal
    public static void  viewAllTasks()//if there is no task there is no text to display
    {
        
        if(ifitsempty())
        {
            System.out.println("No tasks to display.");
        }
        else{
        System.out.println("Tasks: ");
        if(taskList.size()!=0)
        {
            for(int i = 0;i<taskList.size();i++)
            {
                System.out.println(i+1+". "+taskList.get(i) + "(Priority:"+ priorityList.get(i)+" )");
            }
        }
        else
        {
            for(int i = 0; i<count();i++)
            {
                System.out.println(i+1+". "+taskNames[i]+ " (Priority: "+ priorities[i] + " )");
            }
        }
    }

    }

    //exits gracefully:)
    public static void exit()
    {
        System.out.println("Quit!");
    }
 

    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter initial task capacity: ");
        int capacityTask = in.nextInt();
        taskNames = new String[capacityTask];//making the capacities given int
        priorities = new Integer[capacityTask];
        int option = 0; //to silence the compiler
        do
        {
            System.out.print("=== Task Scheduler === \n" + 
                 "1. Add Task \n" + "2. Remove Task \n" + 
                 "3. Update Task Priority \n" + "4. Search Task \n" + 
                 "5. View All Tasks \n" + "6. Exit \n" + 
                "Choose an option: ");
            option = in.nextInt();
            if(option == 1)
            {
                in.nextLine();
                System.out.print("Enter task name: ");
                String taskName = in.nextLine();
            
                if(arrayContains(taskName)||taskName.equals(""))//to check if its empty or already in the list
                {
                    System.out.println("Invalid task input!");
                }
                else
                {
                System.out.print("Enter priority (1=High, 2=Medium, 3=Low): ");
                int priority = in.nextInt();
                if(!(priority==1||priority==2||priority==3))//checking if the given int is valid
                {
                    System.out.println("Invalid priority!");
                }
                else
                {
                    if( count() == capacityTask && taskList.size()==0)//to add all content into array
                    {
                        taskList.addAll(Arrays.asList(taskNames));
                        priorityList.addAll(Arrays.asList(priorities));
                        System.out.println("Array full! Switching to dynamic ArrayList...");
                    }
                    addTask(taskName, priority);   
                }
                }
                
            }

            else if(option == 2)
            {
                in.nextLine();
                System.out.print("Enter task name to remove: ");
                String taskToRemove = in.nextLine();
                if(!arrayContains(taskToRemove))
                {
                    System.out.println("Task not found!");
                }
                else
                {
                    removeTask(taskToRemove);
                }
            }

            else if(option == 3)
            {
                in.nextLine();
                System.out.print("Enter task name to update: ");
                String taskToUpdate = in.nextLine();
                if(arrayContains(taskToUpdate))//if it does not contain dont give the value to the method
                {
                    int oldPriority = oldPriority(taskToUpdate);
                    System.out.println("Current priority: " + oldPriority );
                    System.out.print( "Enter priority (1=High, 2=Medium, 3=Low):");
                    int newPriority= in.nextInt();
                    while(oldPriority == newPriority)//checking the priority if its valid before sending it to the method
                    {
                        System.out.print("New priority cannot be the same as the current priority. Try again.\n" + 
                        " Enter priority (1=High, 2=Medium, 3=Low): ");
                        newPriority=in.nextInt();
                    }
                    updateTaskPriority(taskToUpdate, newPriority);
                    
                }
                else{
                    System.out.println("Task not found.");
                }
            }
            else if(option == 4)
            {
                in.nextLine();//if there is something befor this curser gets the enter
                System.out.println("Enter task name to search: ");
                String nameSearch = in.nextLine();
                searchTask(nameSearch);
            }
            else if(option == 5)
            {
                viewAllTasks();
            }
            else
            {
                exit();
            }
            System.out.println();
        }while(option != 6);//chosenOption
    }
}