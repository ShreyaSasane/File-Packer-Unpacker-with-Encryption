/********************************************************************************************
 * File Name   : MarvellousPacker.java
 * Author      : Shreya Siddharth Sasane
 * Created On  : 22-07-2025
 * Description : This program performs a packing operation by reading all files from a 
 *               given directory and combining them into a single packed file.
 *               It creates a 100-byte header for each file followed by its content.
 *******************************************************************************************
 */

import java.util.*;     // For Scanner
import java.io.*;       // For File, FileInputStream, FileOutputStream, IOException

/********************************************************************************************
 * Class Name  : MarvellousPacker
 * Author      : Shreya Siddharth Sasane
 * Created On  : 22-07-2025
 * Description : Handles the packing operation. Takes directory path and packed file name,
 *               reads all files in the directory, and writes them to a packed file with
 *               metadata headers.
 *******************************************************************************************
 */

class MarvellousPacker
{
    //Characteristics
    private String PackName;    // Name of packed file to create

    private String DirName;     // Directory containing files to pack

/****************************************************************************************
 * Constructor Name : MarvellousPacker
 * Parameters       : String A (Packed File Name), String B (Directory Name)
 * Description      : Initializes the object with directory and file names.
 ****************************************************************************************/

    public MarvellousPacker(String A, String B)
    {
        this.PackName = A;
        this.DirName = B;
    }
/****************************************************************************************
     * Method Name  : PackingActivity
     * Description  : Performs packing of files from specified directory into a single
     *                packed file. Adds 100-byte headers and appends file data sequentially.
****************************************************************************************/

    public void PackingActivity()
    {
        try
        {
            System.out.println("-----------------------------------------------------------------");
            System.out.println("-------------------Marvellous Packer Unpacker--------------------");
            System.out.println("-----------------------------------------------------------------");
            System.out.println("-------------------------Packing Activity------------------------");
            System.out.println("-----------------------------------------------------------------");

            int i = 0, j = 0, iRet = 0, iCountFile = 0;
            
            File fobj = new File(DirName);

            //Check the existance of directory
            if((fobj.exists()) && (fobj.isDirectory()))
            {
                System.out.println(DirName + "is successfully opened");

                File PackObj = new File(PackName); 

                //Create a packed file
                boolean bRet = PackObj.createNewFile();

                if(bRet == false)
                {
                    System.out.println("Unable to create pack file");
                    return;
                }
                System.out.println("Packed file gets successfully created with name : "+PackName);

                //Retive all files from directory
                File Arr[] = fobj.listFiles();

                //Packed File Object
                FileOutputStream foobj = new FileOutputStream(PackObj);
                
                //Buffer for Read and Write Activity
                byte Buffer[] = new byte[1024];

                String Header = null;

                //Directory Traversal
                for(i = 0; i < Arr.length; i++)
                {
                    Header = Arr[i].getName() + " " + Arr[i].length();

                    //Loop to form 100 byte header
                    for(j = Arr.length; j < 100; j++)
                    {
                        Header = Header + " ";
                    }

                    //write header into packed file
                    foobj.write(Header.getBytes());

                    //Open file from directory for reading
                    FileInputStream fiobj = new FileInputStream(Arr[i]);

                    //Write content of file into packed file
                    while((iRet = fiobj.read(Buffer)) != -1)
                    {
                        foobj.write(Buffer,0,iRet);
                        System.out.println("File name scanned :"+Arr[i].getName());
                        System.out.println("File size read is : "+iRet);
                    }

                    fiobj.close();
                    iCountFile++;
                }          
                System.out.println("Packing activity done");

                System.out.println("-----------------------------------------------------------------");
                System.out.println("----------------------Statistical Report-------------------------");
                System.out.println("-----------------------------------------------------------------");

                //to be add
                System.out.println("Total files packed : "+iCountFile);

                System.out.println("-----------------------------------------------------------------");
                System.out.println("---------------Thank you for using our Application---------------");
                System.out.println("-----------------------------------------------------------------");
            }
            else
            {
                System.out.println("There is no such directory");
            }
        } //end of try
        catch(Exception eobj)
        {}
    } //end of PackingActivity function
} //end of MarvellousPacker class

/********************************************************************************************
 * Class Name  : program467
 * Author      : Shreya Siddharth Sasane
 * Created On  : 22-07-2025
 * Description : Entry point of the application. Takes user input for directory and packed 
 *               file name, and invokes packing functionality via MarvellousPacker.
 ********************************************************************************************/

class program467
{
    /****************************************************************************************
     * Method Name  : main
     * Parameters   : String[] A (Command-line arguments)
     * Description  : Main method to start the packing operation by taking user input.
    ****************************************************************************************/

    public static void main(String A[])
    {
        try
        {
            Scanner sobj = new Scanner(System.in);

            System.out.println("Enter the name of Directory that you want to pack : ");
            String DirName = sobj.nextLine();

            System.out.println("Enter the name of file that you want to create for packing : ");
            String PackName = sobj.nextLine();

            MarvellousPacker mobj = new MarvellousPacker(PackName, DirName);

            mobj.PackingActivity();
        }
        catch(Exception eobj)
        {}
    }   //end of main
}   //end of program467 class