package model;

import ultils.Validate;

public abstract class BenhAn {
    protected int stt;
    protected String maBenhAn;
    protected String maBenhNhan;
    protected String tenBenhNhan;
    protected String ngayNhapVien;
    protected String ngayRaVien;
    protected String lyDoNhapVien;

    public BenhAn() {
    }

    public BenhAn(int stt, String maBenhAn, String maBenhNhan, String tenBenhNhan, String ngayNhapVien, String ngayRaVien, String lyDoNhapVien) {
        this.stt = stt;
        this.maBenhAn = maBenhAn;
        this.maBenhNhan = maBenhNhan;
        this.tenBenhNhan = tenBenhNhan;
        this.ngayNhapVien = ngayNhapVien;
        this.ngayRaVien = ngayRaVien;
        this.lyDoNhapVien = lyDoNhapVien;
    }

    public String getMaBenhAn() {
        return maBenhAn;
    }

    public abstract String toCSV();

    @Override
    public String toString() {
        return
                stt +
                        ", " + maBenhAn +
                        ", " + maBenhNhan +
                        ", " + tenBenhNhan +
                        ", " + Validate.formatDateFile(ngayNhapVien) +
                        ", " + Validate.formatDateFile(ngayRaVien) +
                        ", " + lyDoNhapVien
                ;
    }
}
