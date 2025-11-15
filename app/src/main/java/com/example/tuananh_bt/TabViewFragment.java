package com.example.tuananh_bt; // Thay bằng package của bạn

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class TabViewFragment extends Fragment {

    private static final String ARG_TAB_INDEX = "tab_index";
    private int tabIndex;

    public static TabViewFragment newInstance(int tabIndex) {
        TabViewFragment fragment = new TabViewFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_TAB_INDEX, tabIndex);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            tabIndex = getArguments().getInt(ARG_TAB_INDEX);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tab, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        // 1. Chuẩn bị Dữ liệu
        List<MyModel> dataList = prepareData(tabIndex);
        MyAdapter adapter = new MyAdapter(dataList);
        recyclerView.setAdapter(adapter);

        // 2. Thiết lập Kiểu Bố trí Layout (Đúng yêu cầu bài tập)
        switch (tabIndex) {
            case 0: // Tab 1: Dự án (List) -> LinearLayoutManager (Vertical)
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                // Thêm một khoảng cách giữa các item để List trông rõ ràng hơn
                // (Optional: Nếu muốn thêm khoảng cách, bạn cần tạo thêm ItemDecoration)
                break;

            case 1: // Tab 2: Thư viện (Grid) -> GridLayoutManager (2 cột)
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
                // Thêm padding xung quanh (đã có trong fragment_tab.xml)
                break;

            case 2: // Tab 3: Nghệ sĩ (Slider) -> LinearLayoutManager (Horizontal)
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                break;

            default:
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                break;
        }

        return view;
    }

    // Trong TabViewFragment.java
    private List<MyModel> prepareData(int index) {
        List<MyModel> data = new ArrayList<>();

        // *******************************************************************
        // RESOURCE IDs (Đã sắp xếp theo chủ đề)
        // *******************************************************************

        // Ảnh cho Tab 0 (Dự án/List Dọc)
        int[] projectImages = new int[]{
                R.drawable.dhvector,    // Thiết kế Đồ họa Vector
                R.drawable.kientrucar,  // Ảnh chụp Kiến trúc/AR
                R.drawable.kientrucco,  // Ảnh Kiến trúc Cổ
                R.drawable.monalisa     // Phục chế Tác phẩm Cổ điển
        };

        // Ảnh cho Tab 2 (Nghệ sĩ/Slider Ngang)
        int[] artistProfileImages = new int[]{
                R.drawable.fridakahlo,
                R.drawable.leonardo,
                R.drawable.monet,
                R.drawable.picasso,
                R.drawable.vangogh
        };

        // Ảnh cho Tab 1 (Thư viện/Grid Lưới)
        // Dùng các tác phẩm có sẵn: Sương Sớm và Monalisa
        int[] gridArtworks = new int[]{
                R.drawable.suongsom,
                R.drawable.monalisa,
                R.drawable.monet,
                R.drawable.vangogh
        };


        switch (index) {
            case 0: // Tab 1: Dự án (List Dọc) - Sử dụng ảnh luân phiên cho từng dự án
                String[] listProjects = {
                        "Thiết kế Đồ họa Vector cho App",
                        "Dự án Chụp ảnh AR: Sân Thượng",
                        "Nghiên cứu Kiến trúc Cổ Việt Nam",
                        "Phục chế Tác phẩm: Mona Lisa"
                };

                for (int i = 0; i < listProjects.length; i++) {
                    // Lấy ảnh tương ứng với dự án
                    int currentImage = projectImages[i % projectImages.length];
                    data.add(new MyModel(listProjects[i], currentImage));
                }
                break;

            case 1: // Tab 2: Thư viện (Grid Lưới) - Luân phiên các tác phẩm chính
                for (int i = 1; i <= 16; i++) {
                    // Lấy ảnh luân phiên từ Sương Sớm, Monalisa, Monet, VanGogh
                    int currentImage = gridArtworks[i % gridArtworks.length];
                    data.add(new MyModel("Tác Phẩm Grid #" + i + " | Trừu Tượng", currentImage));
                }
                break;

            case 2: // Tab 3: Nghệ sĩ (Slider Ngang) - Sử dụng ảnh profile trực tiếp
                String[] artists = {"Frida Kahlo", "Leonardo Da Vinci", "Claude Monet", "Pablo Picasso", "Vincent Van Gogh"};

                for (int i = 0; i < artists.length; i++) {
                    // Sử dụng ảnh profile tương ứng
                    data.add(new MyModel("Nghệ Sĩ: " + artists[i], artistProfileImages[i]));
                }
                break;
        }
        return data;
    }
}