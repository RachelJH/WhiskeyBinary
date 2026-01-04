package com.example.whiskeybinary;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;

//위스키 정보
public class Fragment1 extends Fragment {
    private RecyclerView recyclerView;
    private WhiskeyAdapter whiskeyAdapter;
    private List<Whiskey> whiskeyList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment1, container, false);
        recyclerView = v.findViewById(R.id.recyclerView);
        whiskeyList = new ArrayList<>();

        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("whiskeys");
        String whiskeyId = databaseReference.push().getKey();

        //리사이클러뷰에 아이템 추가
        whiskeyList.add(new Whiskey("Dalmore 12Years", 4.2, R.drawable.dalmore12, "Dalmore 12는 스코틀랜드의 위스키로, Dalmore의 전통적인 스타일을 대표하는 제품 중 하나입니다. 이 위스키는 12년 동안 오랫동안 숙성되어 풍부한 과일향과 다크 초콜릿, 살구 등의 풍미가 어우러진 부드러운 맛을 제공합니다. 깊고 진한 색상과 함께 품격 있는 선택으로 알려져 있습니다."));
        whiskeyList.add(new Whiskey("Hibiki Harmony", 4.2, R.drawable.hibikiharmony, "Hibiki Harmony는 일본의 위스키로, 고급스러운 블렌딩 기술로 유명합니다. 다양한 종류의 몰트와 그레인 위스키를 섬세하게 조화롭게 블렌딩하여 만들어졌으며, 꽃과 과일의 향기, 달콤한 맛이 특징입니다. 일본 위스키 중에서도 특유의 섬세함과 균형감으로 인해 많은 사랑을 받고 있습니다."));
        whiskeyList.add(new Whiskey("Ardbeg 10Years", 4.2, R.drawable.ardbeg10, "Ardbeg는 이슬레이 지역에서 온 위스키 브랜드로, 10년 숙성된 제품은 강렬한 연기와 톡 쏘는 풍미가 돋보입니다. 특유의 페트 향과 스모키한 맛으로 애호자들에게 사랑받고 있으며, 이를 통해 이슬레이 위스키의 대표적인 맛을 체험할 수 있습니다."));
        whiskeyList.add(new Whiskey("GlenMorangie 12Years", 4.2, R.drawable.glenmorangie12, "GlenMorangie 12는 스코틀랜드의 퓨어 싱글 몰트 위스키로, 12년 동안 숙성되어 부드럽고 꽃향이 특징입니다. 오렌지 껍질, 바닐라, 꿀 등의 달콤하고 풍부한 맛이 인상적이며, 고급스러운 품질을 갖추고 있습니다."));
        whiskeyList.add(new Whiskey("Wild Turkey", 4.2, R.drawable.wildturkey, "미국의 대표적인 켄터키 스트레이트 버번 위스키 브랜드 중 하나인 Wild Turkey는 풍부한 맛과 강렬한 알코올 함량으로 유명합니다. 다크 페츠와 바닐라의 풍미, 토스트된 오크 향이 조화를 이루며, 고급스러운 양조 기술을 바탕으로 제작됩니다."));
        whiskeyList.add(new Whiskey("Royal Salute", 4.2, R.drawable.royalsalute, "Royal Salute는 Chivas Regal의 프리미엄 라인으로, 최소 21년 동안 숙성된 위스키를 사용하여 만들어집니다. 깊고 풍부한 향과 복잡한 맛을 지닌 이 위스키는 귀족적인 품격과 함께 오랜 역사를 자랑합니다."));
        whiskeyList.add(new Whiskey("The Glenlivet", 4.2, R.drawable.theglenlivet, "스코틀랜드의 스페이사이드 지역에서 생산되는 The Glenlivet은 가장 오래된 싱글 몰트 위스키 중 하나로, 깨끗하고 고급스러운 맛이 특징입니다. 신선하면서도 꽃향과 과일향이 어우러져 있습니다."));
        whiskeyList.add(new Whiskey("Balvenie", 4.2, R.drawable.balvenie, "Balvenie는 스코틀랜드의 디스트릭트 스페이사이드에서 유래한 위스키로, 수제로 만들어지는 과정이 특징입니다. 균형잡힌 풍미와 다양한 숙성 과정을 통해 독특한 맛을 즐길 수 있습니다."));
        whiskeyList.add(new Whiskey("Jim Beam", 4.2, R.drawable.jimbeam, "미국 켄터키에서 온 Jim Beam은 부드럽고 달콤한 맛이 특징인 버번 위스키입니다. 켄터키 위스키의 전통을 이어가며, 고급스러운 품질을 제공합니다."));
        whiskeyList.add(new Whiskey("Chivas Regal", 4.2, R.drawable.chivasregal, "Chivas Regal은 스코틀랜드의 블렌디드 위스키로, 다양한 스코틀랜드 위스키를 믹싱하여 부드럽고 균형 잡힌 맛을 선사하는 브랜드입니다"));
        whiskeyList.add(new Whiskey("Jameson", 4.2, R.drawable.jameson, "Jameson은 아일랜드 출신의 위스키로, 가벼운 곡물 향과 부드러운 맛이 특징입니다. 세계적으로 인기가 높은 아일랜드 위스키 중 하나입니다."));
        whiskeyList.add(new Whiskey("The Macallan", 4.2, R.drawable.themacallan, "스코틀랜드의 The Macallan은 고급 모alt 위스키로, 다양한 숙성 시간과 체리 오크통에서 숙성되어 풍부한 향과 맛이 돋보입니다. 세계적인 위스키 컬렉터들 사이에서도 높은 평가를 받고 있습니다."));
        whiskeyList.add(new Whiskey("Glenfiddich", 4.2, R.drawable.glenfiddich, "Glenfiddich는 스코틀랜드의 스페이사이드 지역에서 유래한 스코틀랜드의 스페이사이드 싱글 몰트 위스키입니다. Glenfiddich는 1886년에 설립된 가장 오래된 가족 소유의 위스키 양조장 중 하나로, 고유한 산양 로고로 유명합니다. 과일과 꽃의 향기가 특징인 이 위스키는 켄터키 위스키보다 가볍고 깨끗한 맛으로 인해 많은 이들에게 선호되고 있습니다."));
        whiskeyList.add(new Whiskey("Bells", 4.2, R.drawable.bells, "Bells는 스코틀랜드의 블렌디드 위스키 브랜드입니다. 부드럽고 가벼운 맛으로 잘 알려져 있으며, 다양한 시점에서 즐기기에 적합한 위스키입니다. 가격대가 합리적이어서 많은 소비자에게 인기를 끌고 있습니다."));
        whiskeyList.add(new Whiskey("Suntory", 4.2, R.drawable.suntory, "Suntory는 일본의 위스키 브랜드 중 하나로, 고급스러우면서도 섬세한 일본 위스키를 대표합니다. 일본의 정교한 양조 기술과 숙성 과정을 통해 만들어진 Suntory 위스키는 깊은 풍미와 균형 잡힌 맛으로 꾸준한 인기를 얻고 있습니다."));
        whiskeyList.add(new Whiskey("Kirkland Whiskey", 4.2, R.drawable.kirklandwhiskey, "Kirkland Whiskey는 Costco의 프라이빗 브랜드로, 다양한 스타일의 위스키를 생산합니다. Costco의 브랜드로서 가격대가 합리적이면서도 품질을 유지하고 있어 많은 소비자들에게 선택되고 있습니다."));
        whiskeyList.add(new Whiskey("Jack Daniel's", 4.2, R.drawable.jackdaniels, "Jack Daniel's는 미국 테네시 주 출신의 버번 위스키 브랜드로, 캐러멜과 바닐라의 달콤한 풍미와 함께 특유의 스모키한 맛이 인상적입니다. 차별화된 숙성 프로세스로 만들어진 이 위스키는 고유한 특징으로 많은 팬을 확보하고 있습니다."));
        whiskeyList.add(new Whiskey("Johnnie Walker", 4.2, R.drawable.johnniewalker, "Johnnie Walker는 스코틀랜드의 블렌디드 위스키로, 색상별로 다양한 시리즈를 제공합니다. 블랙 라벨, 블루 라벨 등 각각의 시리즈는 특유의 맛과 향으로 구별되며, 글로벌하게 많은 팬을 확보하고 있는 브랜드입니다."));
        whiskeyList.add(new Whiskey("Ballantine's", 4.2, R.drawable.ballantines, "Ballantine's는 스코틀랜드의 블렌디드 위스키로, 부드럽고 균형 잡힌 맛으로 유명합니다. 다양한 곡물과 몰트 위스키의 조화가 어우러져 복잡하지만 부드러운 풍미를 제공합니다. 여러 해의 블렌딩 경험을 통해 만들어진 이 위스키는 세계적으로 많은 사랑을 받고 있습니다."));


/*
        //파이어베이스에 데이터 저장하기(이미 입력 완료됐기에 주석)
        Whiskey whiskey1 = new Whiskey("Dalmore 12Years", 4.2, R.drawable.dalmore12,"Dalmore 12는 스코틀랜드의 위스키로, Dalmore의 전통적인 스타일을 대표하는 제품 중 하나입니다. 이 위스키는 12년 동안 오랫동안 숙성되어 풍부한 과일향과 다크 초콜릿, 살구 등의 풍미가 어우러진 부드러운 맛을 제공합니다. 깊고 진한 색상과 함께 품격 있는 선택으로 알려져 있습니다.", whiskeyId);
        Whiskey whiskey2 = new Whiskey("Hibiki Harmony", 4.2, R.drawable.hibikiharmony, "Hibiki Harmony는 일본의 위스키로, 고급스러운 블렌딩 기술로 유명합니다. 다양한 종류의 몰트와 그레인 위스키를 섬세하게 조화롭게 블렌딩하여 만들어졌으며, 꽃과 과일의 향기, 달콤한 맛이 특징입니다. 일본 위스키 중에서도 특유의 섬세함과 균형감으로 인해 많은 사랑을 받고 있습니다.", whiskeyId);
        Whiskey whiskey3 = new Whiskey("Ardbeg 10Years", 4.2, R.drawable.ardbeg10, "Ardbeg는 이슬레이 지역에서 온 위스키 브랜드로, 10년 숙성된 제품은 강렬한 연기와 톡 쏘는 풍미가 돋보입니다. 특유의 페트 향과 스모키한 맛으로 애호자들에게 사랑받고 있으며, 이를 통해 이슬레이 위스키의 대표적인 맛을 체험할 수 있습니다.", whiskeyId);
        Whiskey whiskey4 = new Whiskey("GlenMorangie 12Years", 4.2, R.drawable.glenmorangie12, "GlenMorangie 12는 스코틀랜드의 퓨어 싱글 몰트 위스키로, 12년 동안 숙성되어 부드럽고 꽃향이 특징입니다. 오렌지 껍질, 바닐라, 꿀 등의 달콤하고 풍부한 맛이 인상적이며, 고급스러운 품질을 갖추고 있습니다.", whiskeyId);
        Whiskey whiskey5 = new Whiskey("Wild Turkey", 4.2, R.drawable.wildturkey, "미국의 대표적인 켄터키 스트레이트 버번 위스키 브랜드 중 하나인 Wild Turkey는 풍부한 맛과 강렬한 알코올 함량으로 유명합니다. 다크 페츠와 바닐라의 풍미, 토스트된 오크 향이 조화를 이루며, 고급스러운 양조 기술을 바탕으로 제작됩니다.", whiskeyId);
        Whiskey whiskey6 = new Whiskey("Royal Salute", 4.2, R.drawable.royalsalute, "Royal Salute는 Chivas Regal의 프리미엄 라인으로, 최소 21년 동안 숙성된 위스키를 사용하여 만들어집니다. 깊고 풍부한 향과 복잡한 맛을 지닌 이 위스키는 귀족적인 품격과 함께 오랜 역사를 자랑합니다.", whiskeyId);
        Whiskey whiskey7 = new Whiskey("The Glenlivet", 4.2, R.drawable.theglenlivet, "스코틀랜드의 스페이사이드 지역에서 생산되는 The Glenlivet은 가장 오래된 싱글 몰트 위스키 중 하나로, 깨끗하고 고급스러운 맛이 특징입니다. 신선하면서도 꽃향과 과일향이 어우러져 있습니다.", whiskeyId);
        Whiskey whiskey8 = new Whiskey("Balvenie", 4.2, R.drawable.balvenie, "Balvenie는 스코틀랜드의 디스트릭트 스페이사이드에서 유래한 위스키로, 수제로 만들어지는 과정이 특징입니다. 균형잡힌 풍미와 다양한 숙성 과정을 통해 독특한 맛을 즐길 수 있습니다.", whiskeyId);
        Whiskey whiskey9 = new Whiskey("Jim Beam", 4.2, R.drawable.jimbeam, "미국 켄터키에서 온 Jim Beam은 부드럽고 달콤한 맛이 특징인 버번 위스키입니다. 켄터키 위스키의 전통을 이어가며, 고급스러운 품질을 제공합니다.", whiskeyId);
        Whiskey whiskey10 = new Whiskey("Chivas Regal", 4.2, R.drawable.chivasregal, "Chivas Regal은 스코틀랜드의 블렌디드 위스키로, 다양한 스코틀랜드 위스키를 믹싱하여 부드럽고 균형 잡힌 맛을 선사하는 브랜드입니다", whiskeyId);
        Whiskey whiskey11 = new Whiskey("Jameson", 4.2, R.drawable.jameson, "Jameson은 아일랜드 출신의 위스키로, 가벼운 곡물 향과 부드러운 맛이 특징입니다. 세계적으로 인기가 높은 아일랜드 위스키 중 하나입니다.", whiskeyId);
        Whiskey whiskey12 = new Whiskey("The Macallan", 4.2, R.drawable.themacallan, "스코틀랜드의 The Macallan은 고급 모alt 위스키로, 다양한 숙성 시간과 체리 오크통에서 숙성되어 풍부한 향과 맛이 돋보입니다. 세계적인 위스키 컬렉터들 사이에서도 높은 평가를 받고 있습니다.", whiskeyId);
        Whiskey whiskey13 = new Whiskey("Glenfiddich", 4.2, R.drawable.glenfiddich, "Glenfiddich는 스코틀랜드의 스페이사이드 지역에서 유래한 스코틀랜드의 스페이사이드 싱글 몰트 위스키입니다. Glenfiddich는 1886년에 설립된 가장 오래된 가족 소유의 위스키 양조장 중 하나로, 고유한 산양 로고로 유명합니다. 과일과 꽃의 향기가 특징인 이 위스키는 켄터키 위스키보다 가볍고 깨끗한 맛으로 인해 많은 이들에게 선호되고 있습니다.", whiskeyId);
        Whiskey whiskey14 = new Whiskey("Bells", 4.2, R.drawable.bells, "Bells는 스코틀랜드의 블렌디드 위스키 브랜드입니다. 부드럽고 가벼운 맛으로 잘 알려져 있으며, 다양한 시점에서 즐기기에 적합한 위스키입니다. 가격대가 합리적이어서 많은 소비자에게 인기를 끌고 있습니다.", whiskeyId);
        Whiskey whiskey15 = new Whiskey("Suntory", 4.2, R.drawable.suntory, "Suntory는 일본의 위스키 브랜드 중 하나로, 고급스러우면서도 섬세한 일본 위스키를 대표합니다. 일본의 정교한 양조 기술과 숙성 과정을 통해 만들어진 Suntory 위스키는 깊은 풍미와 균형 잡힌 맛으로 꾸준한 인기를 얻고 있습니다.", whiskeyId);
        Whiskey whiskey16 = new Whiskey("Kirkland Whiskey", 4.2, R.drawable.kirklandwhiskey, "Kirkland Whiskey는 Costco의 프라이빗 브랜드로, 다양한 스타일의 위스키를 생산합니다. Costco의 브랜드로서 가격대가 합리적이면서도 품질을 유지하고 있어 많은 소비자들에게 선택되고 있습니다.", whiskeyId);
        Whiskey whiskey17 = new Whiskey("Jack Daniel's", 4.2, R.drawable.jackdaniels, "Jack Daniel's는 미국 테네시 주 출신의 버번 위스키 브랜드로, 캐러멜과 바닐라의 달콤한 풍미와 함께 특유의 스모키한 맛이 인상적입니다. 차별화된 숙성 프로세스로 만들어진 이 위스키는 고유한 특징으로 많은 팬을 확보하고 있습니다.", whiskeyId);
        Whiskey whiskey18 = new Whiskey("Johnnie Walker", 4.2, R.drawable.johnniewalker, "Johnnie Walker는 스코틀랜드의 블렌디드 위스키로, 색상별로 다양한 시리즈를 제공합니다. 블랙 라벨, 블루 라벨 등 각각의 시리즈는 특유의 맛과 향으로 구별되며, 글로벌하게 많은 팬을 확보하고 있는 브랜드입니다.", whiskeyId);
        Whiskey whiskey19 = new Whiskey("Ballantine's", 4.2, R.drawable.ballantines, "Ballantine's는 스코틀랜드의 블렌디드 위스키로, 부드럽고 균형 잡힌 맛으로 유명합니다. 다양한 곡물과 몰트 위스키의 조화가 어우러져 복잡하지만 부드러운 풍미를 제공합니다. 여러 해의 블렌딩 경험을 통해 만들어진 이 위스키는 세계적으로 많은 사랑을 받고 있습니다.", whiskeyId);


        databaseReference.child(whiskey1.getName()).setValue(whiskey1);
        databaseReference.child(whiskey2.getName()).setValue(whiskey2);
        databaseReference.child(whiskey3.getName()).setValue(whiskey3);
        databaseReference.child(whiskey4.getName()).setValue(whiskey4);
        databaseReference.child(whiskey5.getName()).setValue(whiskey5);
        databaseReference.child(whiskey6.getName()).setValue(whiskey6);
        databaseReference.child(whiskey7.getName()).setValue(whiskey7);
        databaseReference.child(whiskey8.getName()).setValue(whiskey8);
        databaseReference.child(whiskey9.getName()).setValue(whiskey9);
        databaseReference.child(whiskey10.getName()).setValue(whiskey10);
        databaseReference.child(whiskey11.getName()).setValue(whiskey11);
        databaseReference.child(whiskey12.getName()).setValue(whiskey12);
        databaseReference.child(whiskey13.getName()).setValue(whiskey13);
        databaseReference.child(whiskey14.getName()).setValue(whiskey14);
        databaseReference.child(whiskey15.getName()).setValue(whiskey15);
        databaseReference.child(whiskey16.getName()).setValue(whiskey16);
        databaseReference.child(whiskey17.getName()).setValue(whiskey17);
        databaseReference.child(whiskey18.getName()).setValue(whiskey18);
        databaseReference.child(whiskey19.getName()).setValue(whiskey19);
*/



        whiskeyAdapter = new WhiskeyAdapter(whiskeyList, getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(whiskeyAdapter);


        return v;
    }


}
