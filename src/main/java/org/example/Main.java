package org.example;

import java.util.Arrays;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        FileSystem fs=new FileSystem();
//        fs.addFile("/root/file/strs",new Folder("new folder",null));
//        String[] arr=new String[]{"first","second","third","fourth"};
//        String result= Arrays.stream(arr)
//                        .skip(2)
//                                .collect(Collectors.joining("/"));
//
//        System.out.println("result: "+result);

        FileSystem fs=new FileSystem();
        File textFile=new File("doc1.txt",null);
        File newTextFile=new File("untitled.txt",null);

        newTextFile.setContent("abcd 1234");
        textFile.setContent("Hello World");

        fs.addFile("/Documents/doc1.txt",textFile);
        fs.addFile("/Documents/new_folder/untitled.txt",newTextFile);
        FileSystemEntry retrieved=fs.getFile("/Documents/doc1.txt");
        FileSystemEntry retrieved2=fs.getFile("/Documents/new_folder/untitled.txt");
        System.out.println(retrieved);
        if(retrieved instanceof File){
            System.out.println("inside the retrieved check");
            System.out.println(((File) retrieved).getContent());
        }
        if(retrieved instanceof File){
            System.out.println("inside the retrieved check");
            System.out.println(((File) retrieved2).getContent());
        }

    }
}