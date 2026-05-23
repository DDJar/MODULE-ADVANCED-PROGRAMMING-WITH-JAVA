package ultils;

import model.BenhAn;
import model.BenhAnThuong;
import model.BenhAnVIP;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReadAndWriteFile {
    public static List<BenhAn> readFile(String path) {

        List<BenhAn> list = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(path)
                    );

            String line;

            while ((line = br.readLine()) != null) {

                String[] arr = line.split(",");

                int stt = Integer.parseInt(arr[0]);
                String maBA = arr[1];
                String maBN = arr[2];
                String ten = arr[3];
                String ngayNhap = arr[4];
                String ngayRa = arr[5];
                String lyDo = arr[6];

                // BENH AN THUONG
                if (arr.length == 8 &&
                        arr[7].matches("\\d+")) {

                    double phi =
                            Double.parseDouble(arr[7]);

                    list.add(
                            new BenhAnThuong(
                                    stt,
                                    maBA,
                                    maBN,
                                    ten,
                                    ngayNhap,
                                    ngayRa,
                                    lyDo,
                                    phi
                            )
                    );
                }

                // BENH AN VIP
                else {

                    String vip = arr[7];

                    list.add(
                            new BenhAnVIP(
                                    stt,
                                    maBA,
                                    maBN,
                                    ten,
                                    ngayNhap,
                                    ngayRa,
                                    lyDo,
                                    vip
                            )
                    );
                }
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    public static void writeFile(String path, List<BenhAn> list) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(path));

            for (BenhAn ba : list) {
                bw.write(ba.toCSV());
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
