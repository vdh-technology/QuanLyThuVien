package QuanLyThuVien;

public class TinhPhiMuon {
    public double tinhPhi(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Doi tuong sach khong duoc null.");
        }
        if (book.getBookType() == null) {
            throw new IllegalStateException("Sach chua co thong tin BookType.");
        }

        int soLuong = book.getSoLuongMuon();
        double donGia = book.getDonGia();
        int soNgayTre = book.getSoNgayTre();
        double tienPhatMoiNgay = book.getBookType().getTienPhatMoiNgay();

        double phi = soLuong * donGia;
        if (soNgayTre > 0) {
            phi += soNgayTre * tienPhatMoiNgay * soLuong;
        }
        return phi;
    }
}