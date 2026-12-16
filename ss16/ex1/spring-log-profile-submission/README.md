# Bai tap 1 - Cau hinh Log Level theo Spring Profile

## 1. Muc tieu
Su dung Spring Profiles de cau hinh muc log rieng cho moi truong Dev va Production.

## 2. Cau truc file
Dat cac file YAML trong `src/main/resources/` cua project Spring Boot:

- `application.yml`: cau hinh chung, khong khai bao `logging.level`.
- `application-dev.yml`: `root: DEBUG`.
- `application-prod.yml`: `root: INFO` va `com.example: INFO`.

> Luu y: `com.example` la package theo de bai. Neu package code thuc te khac, thay `com.example` bang package goc cua ung dung.

## 3. Chay ung dung voi profile prod

Windows CMD:
```cmd
gradlew.bat bootRun --args="--spring.profiles.active=prod"
```

Linux/macOS:
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

Hoac chay file JAR:
```bash
java -jar ten-ung-dung.jar --spring.profiles.active=prod
```

## 4. Ket qua can kiem chung
Khi profile `prod` duoc kich hoat:
- Log tu muc INFO tro len duoc hien thi (INFO, WARN, ERROR).
- Log DEBUG khong duoc hien thi.
- Muc log cua package `com.example` duoc gioi han o INFO.

## 5. Anh minh chung
Sau khi chay ung dung thuc te voi profile `prod`, chup man hinh console the hien:
1. Profile `prod` da duoc kich hoat.
2. Co log INFO tro len.
3. Khong co log DEBUG.

Luu anh vao thu muc nay voi ten `screenshot.png`.

## 6. Luu y
Day la cac file cau hinh mau de ap dung vao project Spring Boot hien co. Ghép noi dung nay vao cac file tuong ung trong `src/main/resources/`; khong ghi de cac cau hinh database, port hoac cau hinh chung khac cua project.
