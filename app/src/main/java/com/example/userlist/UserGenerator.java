package com.example.userlist;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;

public class UserGenerator {
    private static final int[] Photo = {
            R.drawable.photo_1,
            R.drawable.photo_2,
            R.drawable.photo_3,
            R.drawable.photo_4,
            R.drawable.photo_5
    };

    private static final String[] FIRST_NAMES = {
            "Юлия", "Артем", "Игорь", "Наталья", "Анна",
            "Иван", "Алексей", "Екатерина", "Кирилл", "Дмитрий"
    };

    private static final String[] LAST_NAMES = {
            "Савченко", "Савельев", "Дятлов", "Кузнецова", "Краснова",
            "Платов", "Власов", "Соколова", "Петров", "Плахов"
    };

    private static final String[] COUNTRIES = {
            "Россия", "Южная Корея", "Италия", "Франция"
    };
    private static final String[] CITIES = {
            "Москва", "Нижний Новгород", "Сеул", "Канвандо", "Милан", "Париж"
    };

//    private static class Country {
//        String name;
//        String[] city;
//
//        Country(String name, String[] city) {
//            this.name = name;
//            this.city = city;
//        }
//    }

    private Random random = new Random();

    public List<UserModel> generateUsers(int count) {
        List<UserModel> users = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            users.add(generateUser());
        }

        return users;
    }

    private UserModel generateUser() {
        int photoId = Photo[random.nextInt(Photo.length)];

        String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];

        String country = COUNTRIES[random.nextInt(COUNTRIES.length)];
        String cityName = CITIES[random.nextInt(CITIES.length)];

        int age = 14 + random.nextInt(86);
        long birthDate = generateBirthDateFromAge(age);

        return new UserModel(photoId, firstName, lastName, birthDate, country, cityName);
    }

    private long generateBirthDateFromAge(int age) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));

        calendar.add(Calendar.YEAR, -age);

        calendar.set(Calendar.MONTH, random.nextInt(12));

        int maxDay = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        calendar.set(Calendar.DAY_OF_MONTH, 1 + random.nextInt(maxDay));

        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        return calendar.getTimeInMillis();
    }
}
