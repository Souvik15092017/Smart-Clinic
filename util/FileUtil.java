package util;

import model.Prescription;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;

public class FileUtil {
    public static boolean savePrescriptionToFile(Prescription p)
    {
        try
        {
            File directory=new File("prescriptions");
            if(directory.exists()==false)
            {
                directory.mkdirs();
            }
            int Patient_id=p.getAppointment().getPatient().getId();
            String filename="prescriptions/Patient_"+Patient_id+".txt";

            BufferedWriter bw=new BufferedWriter(new FileWriter(filename,true));
            bw.write("======= Prescription Details =======\n");
            bw.write("Prescription ID: " + p.getprescriptionId() + "\n");
            bw.write("Doctor: " + p.getAppointment().getDoctor().getName() + "\n");
            bw.write("Patient: " + p.getAppointment().getPatient().getName() + "\n");
            bw.write("Diagnosis: " + p.getDiagnosis() + "\n");
            bw.write("Medicines:\n");

            for(String med : p.getMedicine())
            {
                bw.write("- "+med+"\n");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            bw.write("Issued On: " + LocalDateTime.now().format(formatter) + "\n");
            bw.write("================================\n\n");

            bw.close();
            return true;

        }
        catch(IOException e)
        {
            System.out.println("Error in writting the prescription in the file:"+e.getMessage());
            return false;
        }
    }
}
