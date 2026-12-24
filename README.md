# Mintahn Client (Fabric 1.21.11)

Mod PvP phong cách Lunar Client cho Fabric 1.21.11, tối ưu nhẹ cho Sodium và Mod Menu.

## Tính năng
- **Menu cài đặt (Right Shift)** giao diện tiếng Việt, phong cách dark mode Lunar.
- **Kéo-thả chỉnh vị trí HUD** trực tiếp trên màn hình.
- **HUD:** FPS, CPS (LMB/RMB), Ping, Tọa độ, Keystrokes, Độ bền giáp, Hiệu ứng thuốc.
- **Tiện ích:** Tự động chạy (ToggleSprint), Sáng tối đa (Fullbright). (Không có Zoom theo yêu cầu).
- **Watermark `_Mintahn`:**
  - Dưới chữ Minecraft ở màn hình chờ.
  - Trên nút "Tiếp tục chơi" khi bấm ESC.
  - Góc dưới bên phải khi mở mọi kho đồ/rương.

## Cách build ra file `.jar`
1. Mở thư mục `mintahn-client` bằng IntelliJ IDEA (cài JDK 21) rồi chạy task Gradle `build` — hoặc dùng GitHub Actions (đã kèm sẵn file `.github/workflows/build.yml`).
2. Lấy file `mintahn-client-1.0.0.jar` trong `build/libs/` rồi thả vào thư mục `mods` cùng Fabric API, Sodium và Mod Menu.
