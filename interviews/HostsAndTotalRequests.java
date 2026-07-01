package javapractice.interviews;

import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HostsAndTotalRequests {
    public static void main(String[] args) {
        BufferedReader reader = null;
        BufferedWriter writer = null;
        try {
            reader = new BufferedReader(new FileReader("log.txt"));
            StringBuilder fileContent = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.append(line).append("\n");
            }
            String[] splitContent = fileContent.toString().split("\n");
            List<String> hostList = new ArrayList<>();
            for (int i = 0; i < splitContent.length; i += 2) {
                hostList.add(splitContent[i].split("- -")[0]);
            }
            Set<String> uniqueHost = new HashSet<>(hostList);
            reader.close();

            List<String> outputList = new ArrayList<>();
            for (String item : uniqueHost) {
                outputList.add(item + " " + hostList.stream().filter(host -> host.equals(item)).count());
            }

            writer = new BufferedWriter(new FileWriter("output.txt"));
            for (String item : outputList) {
                writer.write(item + "\n");
            }
            writer.close();

            reader = new BufferedReader(new FileReader("output.txt"));
            StringBuilder fileOutput = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                fileOutput.append(line).append("\n");
            }
            System.out.println(fileOutput.toString());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}