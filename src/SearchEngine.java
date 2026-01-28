package src;
import java.io.*;
import java.util.*;
import java.io.File;

public class SearchEngine {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
        HashMap<String, List<String>> hashMap = new HashMap<>();
        File Dir=new File("docs");
        File[] files=Dir.listFiles();
        if(files!=null){
         for(File f:files){
            String fileName=f.getPath();
            // System.out.println(fileName);
           try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String currentLine;

                while ((currentLine = reader.readLine()) != null) {
                    // Split line into words
                    String[] words = currentLine.split("\\s+");

                    for (String str : words) {
                        str = str.replaceAll("[^a-zA-Z]", "").toLowerCase(); // remove punctuation, lowercase
                        if (str.isEmpty()) continue;

                        if (hashMap.containsKey(str)) {
                            List<String> list = hashMap.get(str);
                            if (!list.contains(fileName)) {
                                list.add(fileName);
                            }
                        } else {
                            List<String> list = new ArrayList<>();
                            list.add(fileName);
                            hashMap.put(str, list);
                        }
                    }
                }

            } catch (IOException e) {
                System.out.println("An error occurred while reading the file: " + fileName);
                e.printStackTrace();
            }

         }
        }
    
        // int num = 1;

        // while (num <= 10) {
        //     String fileName = "docs/doc" + num + ".txt";

           
        //     num++;
        // }


while (true) {
    System.out.print("\nEnter a keyword to search (or type 'exit' to quit): ");
    String keyword = sc.nextLine().trim();

    if (keyword.equalsIgnoreCase("exit")) {
        break;
    }

    keyword = keyword.replaceAll("[^a-zA-Z]", "").toLowerCase();

    if (hashMap.containsKey(keyword)) {
        List<String> docs = hashMap.get(keyword);
        System.out.println("Keyword found in: " + docs);
    } else {
        System.out.println("No documents found containing '" + keyword + "'");
    }
}

sc.close();

    }
}
