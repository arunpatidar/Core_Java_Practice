package org.example.InterviewPrograme.Hexaware;

import static java.util.List.of;

import static java.util.stream.Collectors.groupingBy;

public class HexawareDuplicateWithoutStreamCode {
        public static void main(String[] args) {
            int [] arr= {111, 222, 444, 333, 666, 222, 555, 333, 777, 444};
            boolean [] rep = new boolean [arr.length];
            for(int i =0; i<arr.length; i++){
                if(rep[i]) continue;
                for(int j =i+1; j<arr.length; j++){
                    if(arr[i] == arr[j]){
                        System.out.println(arr[i]);
                        rep[j] = true;
                        break;
                    }
                }
            }
        }
    }

