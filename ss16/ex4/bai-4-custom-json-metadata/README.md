# Bai tap 4 - Them Metadata Custom vao Log JSON

## 1. Muc tieu
Them cac truong metadata tuy chinh vao moi dong log JSON de ho tro tim kiem va loc log theo dich vu va moi truong.

## 2. File cau hinh
Dat file `logback-spring.xml` trong `src/main/resources/` cua ung dung Spring Boot.

Trong `LogstashEncoder`, them block:

```xml
<customFields>{"app_name":"order-service","env":"production"}</customFields>
```

Hai truong duoc them vao moi JSON log:
- `app_name`: `order-service`
- `env`: `production`

## 3. Dependency
Neu project chua co Logstash Logback Encoder, them vao `build.gradle` (Gradle Groovy DSL):

```gradle
dependencies {
    implementation 'net.logstash.logback:logstash-logback-encoder:8.1'
}
```

Neu da them dependency o bai tap 3 thi khong can them lai.

## 4. Chay va kiem tra
1. Dat `logback-spring.xml` vao `src/main/resources/`.
2. Chay ung dung Spring Boot.
3. Tao mot so log tu ung dung hoac goi endpoint co ghi log.
4. Quan sat console: moi dong JSON phat sinh phai co hai thuoc tinh `app_name` va `env`.

Vi du phan JSON mong doi:

```json
{
  "app_name": "order-service",
  "env": "production",
  "level": "INFO",
  "message": "..."
}
```

Cac truong mac dinh khac co the khac nhau tuy phien ban va cau hinh encoder.

## 5. Minh chung va nop bai
- Chup man hinh console chay ung dung thuc te, trong do co JSON log hien thi ca `app_name` va `env`.
- Luu anh voi ten `screenshot.png`.
- Dua `logback-spring.xml`, `README.md` va `screenshot.png` len GitHub Public.
- Copy link repository dan vao Portal.

## Luu y
Day la cau hinh mau de ghep vao project Spring Boot hien tai. Neu project da co appender hoac rolling policy tu bai truoc, hay giu lai cac phan can thiet va chi bo sung `customFields` vao encoder dang su dung. Gia tri metadata phai dung nhu de bai: `order-service` va `production`.
