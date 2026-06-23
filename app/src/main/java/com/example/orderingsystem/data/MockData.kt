package com.example.orderingsystem.data

import com.example.orderingsystem.R
import com.example.orderingsystem.models.Details

class MockData {

   fun populateData(): List<Details> = listOf(

       Details(
           1,
           "Yonex CROSSWIND 70",
           "Power attacking badminton racket",
           100.00,
           R.drawable.yonex_c_70,
           "YONEX"
       ),

       Details(
           2,
           "YONEX AEROCLUB TR",
           "Fast speed racket for doubles",
           110.00,
           R.drawable.aero,
           "YONEX"
       ),

       Details(
           3,
           "YONEX LEAGUE 7",
           "Heavy smash power racket",
           150.00,
           R.drawable.league,
           "YONEX"
       ),

       Details(
           4,
           "VICTOR Champion No 1 Badminton",
           "Balanced offensive racket",
           113.00,
           R.drawable.champion,
           "VICTOR"
       ),

       Details(
           5,
           "VICTOR GOLD Badminton ",
           "High quality feather shuttle",
           95.00,
           R.drawable.speed,
           "VICTOR"
       ),

       Details(
           6,
           "VICTOR New Carbon Sonic Max",
           "Anti-slip racket grip tape",
           95.00,
           R.drawable.newcarbon,
           "VICTOR"
       ),

       Details(
           7,
           "LI-NING D8 SPEED 77",
           "Lightweight indoor court shoes",
           99.00,
           R.drawable.lining,
           "LINING"
       ),

       Details(
           8,
           "LI-NING G800 SPEED 77",
           "LI-NING G800 SPEED 77",
           160.00,
           R.drawable.g800,
           "LINING"
       ),

       Details(
           9,
           "RSL SUPERME",
           "2–6 racket storage bag",
           80.00,
           R.drawable.superme,
           "RSL"
       ),

       Details(
           10,
           "RSL ULTIMATE",
           "Sweat absorption wrist support",
           120.00,
           R.drawable.ultimate,
           "RSL"
       )
   )
}