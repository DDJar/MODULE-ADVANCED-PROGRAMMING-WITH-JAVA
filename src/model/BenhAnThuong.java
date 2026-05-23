package model;

public class BenhAnThuong extends BenhAn {
    private double phiNamVien;

    public BenhAnThuong(int stt, String maBenhAn, String maBenhNhan,
                        String tenBenhNhan, String ngayNhapVien,
                        String ngayRaVien, String lyDoNhapVien,
                        double phiNamVien) {

        super(stt, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien, ngayRaVien, lyDoNhapVien);

        this.phiNamVien = phiNamVien;
    }

    @Override
    public String toCSV() {
        return stt + "," + maBenhAn + "," + maBenhNhan + ","
                + tenBenhNhan + "," + ngayNhapVien + ","
                + ngayRaVien + "," + lyDoNhapVien + ","
                + phiNamVien;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + phiNamVien + ".";
    }
}
