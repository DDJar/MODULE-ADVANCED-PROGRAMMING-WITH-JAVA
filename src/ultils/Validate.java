package ultils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Validate {
    // BA-XXX
    public static boolean checkMaBenhAn(String s) {
        return s.matches("^BA-\\d{3}$");
    }

    // BN-XXX
    public static boolean checkMaBenhNhan(String s) {
        return s.matches("^BN-\\d{3}$");
    }

    // Date
    public static boolean checkDate(String date) {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        sdf.setLenient(false);

        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    // Date
    public static boolean compareDate(String ngayNhap,
                                      String ngayRa) {

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd/MM/yyyy");

        try {

            Date d1 = sdf.parse(ngayNhap);
            Date d2 = sdf.parse(ngayRa);

            return !d1.after(d2);

        } catch (ParseException e) {
            return false;
        }
    }

    // VIP
    public static boolean checkVIP(String vip) {

        return vip.equals("VIP I")
                || vip.equals("VIP II")
                || vip.equals("VIP III");
    }
    //  dd/MM/yyyy -> dd-MM-yyyy
    public static String formatDateFile(String date) {

        if (date == null || date.isEmpty()) {
            return "";
        }

        return date.replace("/", "-");
    }

}
