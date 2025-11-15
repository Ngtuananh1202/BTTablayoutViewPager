package com.example.tuananh_bt; // Thay bằng package của bạn

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class FragmentAdapter extends FragmentStateAdapter {

    private static final int NUM_TABS = 3;

    public FragmentAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Trả về một Fragment mới cho mỗi Tab
        return TabViewFragment.newInstance(position);
    }

    @Override
    public int getItemCount() {
        return NUM_TABS;
    }
}