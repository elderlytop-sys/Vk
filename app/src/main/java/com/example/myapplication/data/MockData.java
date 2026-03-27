package com.example.myapplication.data;

import com.example.myapplication.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MockData {

    public static List<App> getApps() {
        List<App> apps = new ArrayList<>();

        // СберБанк
        apps.add(new App(
                1,
                "СберБанк",
                "Удобный онлайн-банкинг",
                "Финансы",
                "Сбер",
                "0+",
                R.drawable.ic_sber,  // иконка приложения
                Arrays.asList(
                        R.drawable.ic_sber_skrin1,  // скриншот 1
                        R.drawable.ic_sber_skrin2   // скриншот 2
                )
        ));

        // Яндекс Карты
        apps.add(new App(
                2,
                "Яндекс Карты",
                "Навигация с пробками",
                "Транспорт",
                "Яндекс",
                "6+",
                R.drawable.ic_yandex,  // иконка приложения
                Arrays.asList(
                        R.drawable.ic_yandex_skrin1,  // скриншот 1
                        R.drawable.ic_yandex_skrin2   // скриншот 2
                )
        ));

        // ВКонтакте
        apps.add(new App(
                3,
                "ВКонтакте",
                "Общайтесь с друзьями",
                "Социальные",
                "VK",
                "12+",
                R.drawable.ic_vk,  // иконка приложения
                Arrays.asList(
                        R.drawable.ic_vk_skrin1,
                        R.drawable.ic_vk_skrin2
                )
        ));

        // Госуслуги
        apps.add(new App(
                4,
                "Госуслуги",
                "Государственные услуги онлайн",
                "Государственные",
                "Минцифры",
                "0+",
                R.drawable.ic_gosuslugi,  // иконка приложения
                Arrays.asList(
                        R.drawable.ic_gosuslugi_skrin1,
                        R.drawable.ic_gosuslugi_skrin2
                )
        ));

        return apps;
    }

    public static App getAppById(int id) {
        for (App app : getApps()) {
            if (app.getId() == id) {
                return app;
            }
        }
        return null;
    }
}