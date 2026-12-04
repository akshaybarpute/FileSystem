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
    public boolean addFile(FileSystemEntry file,String path){
        if(file==null){
            throw new RuntimeException("NULL_FILE");
        }
        String[] paths= Arrays.stream(path.split("/"))
                .filter(s->!s.isEmpty())
                .toArray(String[]::new);

        if(paths.length>1){
//            String[] dirs=Arrays.stream(path.split("/"))
//                    .filter(s->!s.isEmpty())
//                    .toArray(String[]::new);
//            if(dirs.length==2){
//                this.files.put(dirs[1],file);
//                return true;
//            }
            String currentFolderExists=this.ls()
                    .stream()
                    .filter(e->e.equals(paths[0]))
                    .findFirst()
                    .orElse(null);

            if(currentFolderExists==null){
                Folder newFolder=new Folder(paths[0],null);
                this.files.put(paths[0],newFolder);
                String childPath= Arrays.stream(paths)
                        .map(String::toString)
                        .skip(1)
                        .collect(Collectors.joining("/"));

                return newFolder.addFile(file,"/"+childPath);
            }

            FileSystemEntry childFolder=this.files.get(currentFolderExists);
            if(!(childFolder instanceof Folder)){
                throw new RuntimeException("NOT_FOLDER_"+currentFolderExists);
            }
            String childPath= Arrays.stream(paths)
                    .map(String::toString)
                    .skip(1)
                    .collect(Collectors.joining("/"));

            return ((Folder) childFolder).addFile(file,childPath);
        }
            file.setParent(this);
            this.files.put(paths[0],file);
            return true;
    }
    public boolean addFile(FileSystemEntry file){
        if(file==null){
            throw new RuntimeException("NULL_FILE");
        }
        this.files.put(file.getName(),file);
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
        String[] dirs=Arrays.stream(path.split("/"))
                .filter(s->!s.isEmpty())
                .toArray(String[]::new);

        if(dirs.length==1){
            return this.files.get(dirs[0]);
        }
        FileSystemEntry nextFile=this.files.get(dirs[0]);
        if (nextFile==null || !(nextFile instanceof Folder)){
            throw new RuntimeException("INVALID_PATH");
        }
        String newPath=Arrays.stream(dirs)
                .map(String::toString)
                .skip(1)
                .collect(Collectors.joining("/"));
        return ((Folder) nextFile).getFile(newPath);
    }
}
