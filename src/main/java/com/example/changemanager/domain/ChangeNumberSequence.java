package com.example.changemanager.domain;
import jakarta.persistence.*;
@Entity public class ChangeNumberSequence{@Id private Integer year; private int lastSequence; @Version private Long version; protected ChangeNumberSequence(){} public ChangeNumberSequence(Integer y){year=y;} public Integer getYear(){return year;} public int next(){return ++lastSequence;} public int getLastSequence(){return lastSequence;}}
