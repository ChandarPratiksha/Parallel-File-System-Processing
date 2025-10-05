package com.project.utils;

import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class ParallelFileProcessor {

    // ------------------- Word Count for Multiple Files -------------------
    public static String runParallelWordCount(String folderPath, int threads) throws Exception {
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            return "No text files found in the selected folder.";
        }

        ExecutorService fileExecutor = Executors.newFixedThreadPool(Math.min(files.length, threads));
        List<Future<String>> fileResults = new ArrayList<>();

        for (File file : files) {
            fileResults.add(fileExecutor.submit(() -> processSingleFileWordCount(file, threads)));
        }

        StringBuilder sb = new StringBuilder("=== Word Count Results ===\n\n");
        for (Future<String> f : fileResults) {
            sb.append(f.get()).append("\n");
        }

        fileExecutor.shutdown();
        return sb.toString();
    }

    private static String processSingleFileWordCount(File file, int threads) throws Exception {
        List<String> lines = java.nio.file.Files.readAllLines(file.toPath());
        int chunkSize = (int) Math.ceil((double) lines.size() / threads);

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        List<Future<Map<String, Integer>>> results = new ArrayList<>();

        for (int i = 0; i < lines.size(); i += chunkSize) {
            List<String> part = lines.subList(i, Math.min(i + chunkSize, lines.size()));
            results.add(executor.submit(() -> {
                Map<String, Integer> wc = new HashMap<>();
                for (String line : part) {
                    for (String w : line.split("\\s+")) {
                        if (!w.isEmpty()) {
                            wc.put(w, wc.getOrDefault(w, 0) + 1);
                        }
                    }
                }
                return wc;
            }));
        }

        Map<String, Integer> finalCount = new HashMap<>();
        for (Future<Map<String, Integer>> f : results) {
            Map<String, Integer> wc = f.get();
            for (String k : wc.keySet()) {
                finalCount.put(k, finalCount.getOrDefault(k, 0) + wc.get(k));
            }
        }

        executor.shutdown();

        StringBuilder sb = new StringBuilder("File: " + file.getName() + "\n");
        for (Map.Entry<String, Integer> e : finalCount.entrySet()) {
            sb.append(e.getKey()).append(" : ").append(e.getValue()).append("\n");
        }
        sb.append("\n");
        return sb.toString();
    }

    // ------------------- Pattern Search for Multiple Files -------------------
    public static String runParallelPatternSearch(String folderPath, String pattern, int threads) throws Exception {
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            return "No text files found in the selected folder.";
        }

        ExecutorService fileExecutor = Executors.newFixedThreadPool(Math.min(files.length, threads));
        List<Future<String>> fileResults = new ArrayList<>();

        for (File file : files) {
            fileResults.add(fileExecutor.submit(() -> processSingleFilePatternSearch(file, pattern, threads)));
        }

        StringBuilder sb = new StringBuilder("=== Pattern Search Results ===\n\n");
        for (Future<String> f : fileResults) {
            sb.append(f.get()).append("\n");
        }

        fileExecutor.shutdown();
        return sb.toString();
    }

    private static String processSingleFilePatternSearch(File file, String pattern, int threads) throws Exception {
        List<String> lines = java.nio.file.Files.readAllLines(file.toPath());
        int chunkSize = (int) Math.ceil((double) lines.size() / threads);

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        List<Future<List<String>>> results = new ArrayList<>();

        for (int i = 0; i < lines.size(); i += chunkSize) {
            List<String> part = lines.subList(i, Math.min(i + chunkSize, lines.size()));
            results.add(executor.submit(() -> {
                List<String> matches = new ArrayList<>();
                for (String line : part) {
                    if (line.contains(pattern)) {
                        matches.add(line);
                    }
                }
                return matches;
            }));
        }

        List<String> finalMatches = new ArrayList<>();
        for (Future<List<String>> f : results) {
            finalMatches.addAll(f.get());
        }

        executor.shutdown();

        StringBuilder sb = new StringBuilder("File: " + file.getName() + "\n");
        if (finalMatches.isEmpty()) {
            sb.append("No matches found.\n\n");
        } else {
            for (String line : finalMatches) {
                sb.append(line).append("\n");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    // ------------------- Transformation for Multiple Files -------------------
    public static String runParallelTransformation(String folderPath, int threads) throws Exception {
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            return "No text files found in the selected folder.";
        }

        ExecutorService fileExecutor = Executors.newFixedThreadPool(Math.min(files.length, threads));
        List<Future<String>> fileResults = new ArrayList<>();

        for (File file : files) {
            fileResults.add(fileExecutor.submit(() -> processSingleFileTransformation(file, threads)));
        }

        StringBuilder sb = new StringBuilder("=== Transformation Results ===\n\n");
        for (Future<String> f : fileResults) {
            sb.append(f.get()).append("\n");
        }

        fileExecutor.shutdown();
        return sb.toString();
    }

    private static String processSingleFileTransformation(File file, int threads) throws Exception {
        List<String> lines = java.nio.file.Files.readAllLines(file.toPath());
        int chunkSize = (int) Math.ceil((double) lines.size() / threads);

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        List<Future<List<String>>> results = new ArrayList<>();

        for (int i = 0; i < lines.size(); i += chunkSize) {
            List<String> part = lines.subList(i, Math.min(i + chunkSize, lines.size()));
            results.add(executor.submit(() -> {
                List<String> transformed = new ArrayList<>();
                for (String line : part) {
                    transformed.add(line.toUpperCase());
                }
                return transformed;
            }));
        }

        List<String> finalTransformed = new ArrayList<>();
        for (Future<List<String>> f : results) {
            finalTransformed.addAll(f.get());
        }

        executor.shutdown();

        StringBuilder sb = new StringBuilder("File: " + file.getName() + "\n");
        for (String line : finalTransformed) {
            sb.append(line).append("\n");
        }
        sb.append("\n");
        return sb.toString();
    }
}
