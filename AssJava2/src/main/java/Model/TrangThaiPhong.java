/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author vongk
 */
public enum TrangThaiPhong {
    TRONG("Trống"), 
    DA_THUE("Đã cho thuê");

    private String ttphong;

    TrangThaiPhong(String ttphong) {
        this.ttphong = ttphong;
    }

    public String getttphong() {
        return ttphong;
    }
}
