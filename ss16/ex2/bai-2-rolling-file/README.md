# Bai tap 2 - Ghi Log ra file cuon (RollingFile)

## Muc tieu
Cau hinh Logback tu dong xoay file log theo thoi gian va dung luong.

## Cau hinh
Dat `logback-spring.xml` trong `src/main/resources/` cua ung dung Spring Boot.

- Su dung `RollingFileAppender` thay cho `FileAppender`.
- File log hien tai: `logs/app.log`.
- Rolling policy: `SizeAndTimeBasedRollingPolicy`.
- Moi file toi da: `10MB`.
- Luu lich su toi da: `30` ngay (`maxHistory`).
- Ten file cuon: `logs/app-yyyy-MM-dd.i.log`.

## Kiem chung
1. Chay ung dung va tao log muc INFO tro len.
2. Kiem tra file `logs/app.log` duoc tao.
3. De kiem tra xoay theo dung luong, tao du log de vuot nguong 10MB; Logback se tao file cuon co hau to `.1.log`, `.2.log`... trong ngay.
4. Kiem tra cac file cuon theo ngay va gioi han lich su 30 ngay.

Vi du ten file sau khi xoay:
- `logs/app-2023-10-25.0.log`
- `logs/app-2023-10-25.1.log`

Luu y: file log va cac file cuon chi xuat hien sau khi ung dung chay va phat sinh log; khong phai file cau hinh.
