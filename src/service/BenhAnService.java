package service;

import exception.DuplicateMedicalRecordException;
import model.BenhAn;
import model.BenhAnThuong;
import model.BenhAnVIP;
import ultils.ReadAndWriteFile;
import ultils.Validate;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BenhAnService implements IBenhAnService {
    ArrayList<BenhAn> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    @Override
    public void themMoi() {

        int stt = list.size() + 1;

        try {

            String maBA;

            while (true) {
                System.out.println("Nhap ma benh an:");
                maBA = sc.nextLine();

                if (!Validate.checkMaBenhAn(maBA)) {
                    System.out.println("Sai dinh dang");
                    continue;
                }

                boolean check = false;

                for (BenhAn ba : list) {
                    if (ba.getMaBenhAn().equals(maBA)) {
                        check = true;
                        break;
                    }
                }

                if (check) {
                    throw new DuplicateMedicalRecordException("Benh an da ton tai");
                }

                break;
            }

            String maBN;

            while (true) {

                System.out.println("Nhap ma benh nhan:");
                maBN = sc.nextLine();

                if (Validate.checkMaBenhNhan(maBN)) {
                    break;
                }

                System.out.println("Ma benh nhan phai dung BN-XXX");
            }

            System.out.println("Nhap ten:");
            String ten = sc.nextLine();

            String ngayNhap;

            while (true) {

                System.out.println("Nhap ngay nhap vien:");
                ngayNhap = sc.nextLine();

                if (Validate.checkDate(ngayNhap)) {
                    break;
                }

                System.out.println("Ngay phai dung dd/MM/yyyy");
            }

            String ngayRa;

            while (true) {

                System.out.println("Nhap ngay ra vien:");
                ngayRa = sc.nextLine();

                // check format
                if (!Validate.checkDate(ngayRa)) {

                    System.out.println("Ngay phai dung dd/MM/yyyy");
                    continue;
                }

                // check ngay nhap <= ngay ra
                if (!Validate.compareDate(ngayNhap, ngayRa)) {

                    System.out.println(
                            "Ngay nhap vien phai <= ngay ra vien"
                    );

                    continue;
                }

                break;
            }

            System.out.println("Nhap ly do:");
            String lyDo = sc.nextLine();

            System.out.println("1. Benh an thuong");
            System.out.println("2. Benh an VIP");

            int choose = Integer.parseInt(sc.nextLine());

            if (choose == 1) {

                System.out.println("Nhap phi nam vien:");
                double phi = Double.parseDouble(sc.nextLine());

                list.add(new BenhAnThuong(
                        stt, maBA, maBN, ten,
                        ngayNhap, ngayRa, lyDo, phi
                ));

            } else {

                String vip;

                while (true) {

                    System.out.println(
                            "Nhap loai VIP (VIP I / VIP II / VIP III):"
                    );

                    vip = sc.nextLine();

                    if (Validate.checkVIP(vip)) {
                        break;
                    }

                    System.out.println(
                            "Chi duoc VIP I, VIP II, VIP III"
                    );
                }
                String thoiHan;

                while (true) {

                    System.out.println("Nhap thoi han VIP:");
                    thoiHan = sc.nextLine();

                    if (Validate.checkDate(thoiHan)) {
                        break;
                    }

                    System.out.println(
                            "Ngay phai dung dd/MM/yyyy"
                    );
                }

                list.add(new BenhAnVIP(
                        stt,
                        maBA,
                        maBN,
                        ten,
                        ngayNhap,
                        ngayRa,
                        lyDo,
                        vip,
                        thoiHan
                ));
            }

            ReadAndWriteFile.writeFile(
                    "src/data/medical_records.csv",
                    list
            );

            System.out.println("Them moi thanh cong");

        } catch (DuplicateMedicalRecordException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void xoa() {

        System.out.println("Nhap ma benh an can xoa:");
        String ma = sc.nextLine();

        BenhAn benhAnCanXoa = null;

        for (BenhAn ba : list) {
            if (ba.getMaBenhAn().equals(ma)) {
                benhAnCanXoa = ba;
                break;
            }
        }

        if (benhAnCanXoa == null) {
            System.out.println("Khong tim thay");
            return;
        }

        System.out.println("Ban co muon xoa khong?");
        System.out.println("1.Yes");
        System.out.println("2.No");

        int choose = Integer.parseInt(sc.nextLine());

        if (choose == 1) {
            list.remove(benhAnCanXoa);

            ReadAndWriteFile.writeFile(
                    "src/data/medical_records.csv",
                    list
            );

            System.out.println("Xoa thanh cong");
        }
    }

    @Override
    public void hienThi() {
        List<BenhAn> list =
                ReadAndWriteFile.readFile(
                        "src/data/medical_records.csv"
                );

        for (BenhAn ba : list) {
            System.out.println(ba);
        }
    }
}
