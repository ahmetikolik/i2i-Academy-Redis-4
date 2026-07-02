package com.i2i.redis;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootApplication
public class RedisApplication implements CommandLineRunner {

    @Autowired
    private StringRedisTemplate redisTemplate; // Redis işlemlerini yürüten nesne

    private final ObjectMapper objectMapper = new ObjectMapper(); // JSON dönüşüm aracı

    public static void main(String[] args) {
        SpringApplication.run(RedisApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== VERI EKLEME BASLADI ===");
        
        // 1. Kısım: Döngüyle 10.000 Person nesnesi üretip Redis'e kaydetme
        for (int i = 1; i <= 10000; i++) {
            Person person = new Person(i, "Personel-" + i, 20 + (i % 30));
            
            // Java nesnesini metne (JSON) çeviriyoruz
            String jsonValue = objectMapper.writeValueAsString(person);
            
            // Redis'e "person:1", "person:2" anahtarlarıyla kaydediyoruz
            redisTemplate.opsForValue().set("person:" + i, jsonValue);
        }
        System.out.println("=== 10.000 VERI REDIS'E BASARIYLA YAZILDI ===");

        System.out.println("\n=== VERI GERI CEKME BASLADI ===");
        
        // 2. Kısım: Verileri geri çekip doğrulama
        for (int i = 1; i <= 10000; i++) {
            String jsonResult = redisTemplate.opsForValue().get("person:" + i);
            
            // Ödevde "birkaçını konsola yazdırın" dediği için sadece ilk 5 tanesini ekrana basıyoruz
            if (i <= 5) {
                Person p = objectMapper.readValue(jsonResult, Person.class);
                System.out.println("Redis'ten Okunan Veri -> " + p);
            }
        }
        System.out.println("=== OKUMA ISLEMI TAMAMLANDI ===");
    }
}