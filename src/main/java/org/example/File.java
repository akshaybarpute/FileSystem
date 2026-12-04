package org.example;

public class File extends FileSystemEntry{
    private String content;
    public File(String name,Folder parent){
        super(name,parent);
    }
    public void setContent(String content){
        this.content=content;
    }
    public String getContent(){
        return this.content;
    }
}
