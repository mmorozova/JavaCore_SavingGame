package hw.saving;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static final String FILE_NAME1 = "save1.dat";
    public static final String FILE_NAME2 = "save2.dat";
    public static final String FILE_NAME3 = "save3.dat";
    public static final String DIR_NAME = "G://Games//savegames//";
    public static final String FILE_ZIP_NAME = "G://Games//savegames//zip.zip";


    public static void main(String[] args) {
        GameProgress gameProgress1 = new GameProgress(10, 20, 3, 3.5);
        GameProgress gameProgress2 = new GameProgress(34, 24, 8, 8.5);
        GameProgress gameProgress3 = new GameProgress(110, 50, 1, 2.9);

        String saveAddress1 = DIR_NAME + FILE_NAME1;
        String saveAddress2 = DIR_NAME + FILE_NAME2;
        String saveAddress3 = DIR_NAME + FILE_NAME3;

        List<String> listFiles = new ArrayList();
        listFiles.add(saveAddress1);
        listFiles.add(saveAddress2);
        listFiles.add(saveAddress3);

        saveGame(saveAddress1, gameProgress1);
        saveGame(saveAddress2, gameProgress2);
        saveGame(saveAddress3, gameProgress3);

        zipFiles(FILE_ZIP_NAME, listFiles);   //создание ZIP- архива в папке - "savegames"

        for(int i = 0; i<listFiles.size(); i++){
            fileDelete(listFiles.get(i));
        }
    }

    public static void fileDelete(String file) {
        Path path = Paths.get(file);
        try {
            Files.delete(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void saveGame(String fileName, GameProgress gameProgress) {
        try (FileOutputStream fos = new FileOutputStream(fileName);
             ObjectOutputStream oos = new ObjectOutputStream(fos)
        ) {
            oos.writeObject(gameProgress);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void zipFiles(String pathToArchive, List<String>files){
        try (ZipOutputStream zot = new ZipOutputStream(new FileOutputStream(pathToArchive))) {
            for (String fileName : files) {
                try (FileInputStream fis = new FileInputStream(fileName)) {
                    File f = new File(fileName);
                    ZipEntry entry = new ZipEntry(f.getName());
                    zot.putNextEntry(entry);
                    while (fis.available() > 0) {
                        zot.write(fis.read());
                    }
                    zot.closeEntry();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
