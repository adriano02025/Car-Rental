package org.adriano.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileHandler<T> {
    private static final String DATA_DIRECTORY = "data/";
    private Gson gson;

    public FileHandler() {
        this.gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .setPrettyPrinting()
                .create();
        
        File directory = new File(DATA_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    public void saveToFile(List<T> data, String filename) {
        try (Writer writer = new FileWriter(DATA_DIRECTORY + filename)) {
            gson.toJson(data, writer);
            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving to file: " + e.getMessage());
        }
    }

    public List<T> loadFromFile(String filename, Type typeOfT) {
        File file = new File(DATA_DIRECTORY + filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(file)) {
            List<T> data = gson.fromJson(reader, typeOfT);
            System.out.println("Data loaded from " + filename);
            return data != null ? data : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error loading from file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void saveObjectToFile(T object, String filename) {
        try (Writer writer = new FileWriter(DATA_DIRECTORY + filename)) {
            gson.toJson(object, writer);
            System.out.println("Object saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving object to file: " + e.getMessage());
        }
    }

    public T loadObjectFromFile(String filename, Class<T> classOfT) {
        File file = new File(DATA_DIRECTORY + filename);
        if (!file.exists()) {
            return null;
        }

        try (Reader reader = new FileReader(file)) {
            T object = gson.fromJson(reader, classOfT);
            System.out.println("Object loaded from " + filename);
            return object;
        } catch (IOException e) {
            System.err.println("Error loading object from file: " + e.getMessage());
            return null;
        }
    }

    public void appendToFile(String content, String filename) {
        try (FileWriter fw = new FileWriter(DATA_DIRECTORY + filename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(content);
            System.out.println("Content appended to " + filename);
        } catch (IOException e) {
            System.err.println("Error appending to file: " + e.getMessage());
        }
    }
}
