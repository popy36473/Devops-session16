# Bai tap 3 - Ghi Log dinh dang JSON

## Muc tieu
Su dung `LogstashEncoder` de ghi log thanh JSON, moi log event tren mot dong, phu hop de thu thap va phan tich bang ELK Stack.

## 1. Them dependency (Gradle)
Mo `build.gradle`, them dong sau vao block `dependencies`:

```gradle
implementation 'net.logstash.logback:logstash-logback-encoder:8.1'
```

Sau do dong bo Gradle.

## 2. Cau hinh Logback
Dat `logback-spring.xml` trong `src/main/resources/`. Cau hinh nay dung `net.logstash.logback.encoder.LogstashEncoder` thay cho pattern encoder mac dinh va ghi JSON ra console.

## 3. Tao loi Exception de kiem tra
Vi du controller nam trong `com.example.demo`. Neu package goc cua project khac, sua dong `package` va dat file vao dung thu muc package.

Chay ung dung, sau do goi:

```text
GET http://localhost:8080/test/error
```

Endpoint se ghi mot log ERROR kem exception. Trong JSON output, thong tin exception/stack trace duoc encoder tu dong dua vao event (tru khi bi tuy chinh loai bo).

## 4. Ket qua mong doi
- Moi log event la mot JSON object tren mot dong (JSON Lines).
- Log exception co thong tin throwable/stack trace trong JSON.
- Khong con log theo pattern plaintext cho appender JSON nay.

## 5. Luu y
- Neu ung dung da co `logback-spring.xml`, hay thay the/cap nhat cau hinh cu, tranh tao hai appender trung lap.
- Controller la ma mau de ghep vao project hien tai; dam bao package phu hop.
- Neu ung dung khong dung port 8080, goi endpoint theo port da cau hinh.
