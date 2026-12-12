package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FileSystem {
    private Folder root;
    public FileSystem(){
        this.root=new Folder("/",null);
    }
    public boolean addFile(String path,FileSystemEntry entry){
        Folder parent=this.resolveParent(path);
        entry.setParent(parent);
        int lastIdx=path.lastIndexOf("/");
        String fileName=path.substring(0,lastIdx);
        parent.addFile(fileName,entry);
        return true;
    }
    private FileSystemEntry resolvePath(String path){

        if(!path.startsWith("/")){
            throw new RuntimeException("PATH_SHOULD_START_WITH_/");
        }
        FileSystemEntry current=this.root;
        String[] subPaths= Arrays.stream(path.split("/"))
                .filter(e->!e.isEmpty())
                .toArray(String[]::new);

        for(String p:subPaths){
            FileSystemEntry next=null;
            if(current!=null && current instanceof Folder){
                next=  ((Folder) current).getFile(p);
            }else{
                throw new RuntimeException("INVALID_PATH");
            }
        }

        return current;
    }

    private Folder resolveParent(String path){
        if(path.equals("/")){
            throw new IllegalArgumentException("ROOT_HAS_NO_PARENT");
        }
        int lastIdx= path.lastIndexOf('/');
        String parentPath= lastIdx==0 ? "/" : path.substring(0,lastIdx);

        FileSystemEntry parent=this.resolvePath(parentPath);

        if(!(parent instanceof Folder)){
            throw new IllegalArgumentException("PARENT_IS_NOT_DIRECTORY");
        }
        return (Folder) parent;
    }


    public FileSystemEntry getFile(String path){
        Folder parent=this.resolveParent(path);
        int lastIdx=path.lastIndexOf("/");
        String fileName=path.substring(0,lastIdx);
        return parent.getFile(fileName);
    }
}
