public class SinhVien {
    private String ma;
    private String ten;
    private int tuoi;
    private float diemTB;
    private int hocKy;
    private String chuyenNganh;

    public SinhVien(String ma, String ten, int tuoi, float diemTB, int hocKy, String chuyenNganh) {
        this.ma = ma;
        this.ten = ten;
        this.tuoi = tuoi;
        this.diemTB = diemTB;
        this.hocKy = hocKy;
        this.chuyenNganh = chuyenNganh;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public int getHocKy() {
        return hocKy;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    public void setHocKy(int hocKy) {
        this.hocKy = hocKy;
    }

    public void setChuyenNganh(String chuyenNganh) {
        this.chuyenNganh = chuyenNganh;
    }
}
