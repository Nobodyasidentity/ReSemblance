package net.mchorizons.semblance;

import net.fabricmc.loader.api.FabricLoader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Config{
    private static Path CONFIG_FILE=FabricLoader.getInstance().getConfigDir().resolve("semblance.properties");
    
    public static void createConfig(){
        try{
            File config=new File(String.valueOf(CONFIG_FILE));
            if(config.createNewFile())writeDefault();
        }catch(IOException e){
            Semblance.LOGGER.warn("An error occurred while creating the config!");
            e.printStackTrace();
        }
    }

    private static void writeDefault(){
        try{
            FileWriter configWriter=new FileWriter(String.valueOf(CONFIG_FILE));
            configWriter.write("#Semblance Config\n");
            configWriter.write("brand=vanilla");
            configWriter.close();
        }catch(IOException e){
            Semblance.LOGGER.warn("An error occurred while creating the config!");
            e.printStackTrace();
        }
    }

    public static String getServerBrand(){
        Properties properties=new Properties();
        try{
            properties.load(Files.newInputStream(CONFIG_FILE));
        }catch(IOException e){
            Semblance.LOGGER.warn("An error occurred while reading the config!");
            e.printStackTrace();
        }
        return properties.getProperty("brand");
    }
}