package org.example;

import java.util.concurrent.locks.ReentrantLock;

public abstract class FileSystemEntry {
    private String name;
    private Folder parent;
    protected ReentrantLock lock;

    public FileSystemEntry(String name,Folder parent){
        this.name=name;
        this.parent=parent;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setParent(Folder folder){
        this.parent=folder;
    }
    public String getName(){
        return this.name;
    }
    public Folder getParent(){
        return this.parent;
    }
}
