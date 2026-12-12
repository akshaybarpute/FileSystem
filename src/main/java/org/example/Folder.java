package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class Folder extends FileSystemEntry{
    Map<String,FileSystemEntry> files;
    public Folder(String name,Folder parent){
        super(name,parent);
        this.files=new ConcurrentHashMap<>();
    }
    public boolean addFile(String name,FileSystemEntry file){
        if(file==null){
            throw new RuntimeException("NULL_FILE");
        }
        file.setName(name);
        this.files.put(name,file);
        return true;
    }
    public List<String> ls(){
        return this.files.entrySet()
                .stream()
                .map(e->{
                    return e.getKey();
                })
                .collect(Collectors.toList());
    }
    public boolean rm(String name){
        return this.files.remove(name)!=null;
    }

    public FileSystemEntry getFile(String path){
        return this.files.get(path);
    }
}
