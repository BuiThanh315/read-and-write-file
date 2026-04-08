import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReadAndWriteFile {

    public static void main(String[] args){
        ReadAndWriteFile readAndWriteFile = new ReadAndWriteFile();
        List<Integer> number = readAndWriteFile.readFile("file.txt");
        if (number.isEmpty()) {
            System.out.println("Danh sách số trống, không có gì để tìm max.");
            return;
        }
        int maxValue = findMax(number);
        readAndWriteFile.writeFile("result.txt", maxValue);
        System.out.println("Đã ghi " + maxValue);
    }

    public List<Integer> readFile(String filePath){
        List<Integer> number = new ArrayList<>();
        try {
            File file = new File(filePath);

            if (!file.exists()){
                throw new FileNotFoundException();
            }

            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String line = "";
            while ((line = bufferedReader.readLine()) != null){
                number.add(Integer.parseInt(line));
            }
            bufferedReader.close();
        } catch (Exception e){
            System.err.println("File không tồn tại hoặc nội dung lỗi !!!");
        }
        return number;
    }

    public void writeFile(String filePath, int max){
        try {
            FileWriter writer = new FileWriter(filePath, true);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.write("Giá trị lớn nhất là: " + max);
            bufferedWriter.newLine();
            bufferedWriter.close();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static int findMax(List<Integer> number){
        int max = number.get(0);
        for (int i=0; i < number.size(); i++){
            if (max < number.get(i)){
                max = number.get(i);
            }
        }
        return max;
    }
}
