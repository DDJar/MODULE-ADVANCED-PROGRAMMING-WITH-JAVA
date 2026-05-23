package model;

public class BenhAnVIP extends BenhAn{
    private String loaiVIP;
    private String thoiHanVIP;

    public BenhAnVIP(int stt, String maBenhAn, String maBenhNhan,
                     String tenBenhNhan, String ngayNhapVien,
                     String ngayRaVien, String lyDoNhapVien,
                     String loaiVIP, String thoiHanVIP) {

        super(stt, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien, ngayRaVien, lyDoNhapVien);

        this.loaiVIP = loaiVIP;
        this.thoiHanVIP = thoiHanVIP;
    }
    public BenhAnVIP(int stt, String maBenhAn, String maBenhNhan,
                     String tenBenhNhan, String ngayNhapVien,
                     String ngayRaVien, String lyDoNhapVien,
                     String loaiVIP) {

        super(stt, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien, ngayRaVien, lyDoNhapVien);

        this.loaiVIP = loaiVIP;
    }
    @Override
    public String toCSV() {
        return stt + "," + maBenhAn + "," + maBenhNhan + ","
                + tenBenhNhan + "," + ngayNhapVien + ","
                + ngayRaVien + "," + lyDoNhapVien + ","
                + loaiVIP ;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + loaiVIP + ". " ;
    }
}
