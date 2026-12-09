package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class TabsPagerAdapter extends FragmentStateAdapter {

    public TabsPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Возвращаем нужный фрагмент в зависимости от номера вкладки
        switch (position) {
            case 0:
                return new InviteTab1Fragment(); // Замените на ваш 1-й фрагмент
            case 1:
                return new InviteTab2Fragment(); // Замените на ваш 2-й фрагмент
            default:
                return new InviteTab1Fragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2; // Общее количество вкладок
    }
}
