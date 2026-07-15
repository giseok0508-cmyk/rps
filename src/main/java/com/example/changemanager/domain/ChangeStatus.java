package com.example.changemanager.domain;
public enum ChangeStatus{REQUESTED("요청 등록","secondary"),READY_TO_DEPLOY("배포 대기","warning"),DEPLOYED("배포 완료","success"); public final String label; public final String badge; ChangeStatus(String l,String b){label=l;badge=b;} public String getLabel(){return label;} public String getBadge(){return badge;}}
