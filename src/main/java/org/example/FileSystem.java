package org.example;

public class FileSystem {
    private Folder root;
    public FileSystem(){
        this.root=new Folder("/",null);
    }
    public boolean addFile(String path,FileSystemEntry entry){
        return this.root.addFile(entry,path);
    }

    public FileSystemEntry getFile(String path){
        return this.root.getFile(path);
    }
}
