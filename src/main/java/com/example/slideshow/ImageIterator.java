package com.example.slideshow;

import java.io.File;
import java.util.*;

public class ImageIterator implements Iterator<ImageFile> {
    private List<ImageFile> images = new ArrayList<>();
    private int currentIndex = 0;

    public ImageIterator(File folder) {
        loadImages(folder);
    }

    private void loadImages(File folder) {
        images.clear();
        if (folder == null || !folder.exists() || !folder.isDirectory()) return;

        File[] files = folder.listFiles((dir, name) -> {
            String lower = name.toLowerCase();
            return lower.endsWith(".jpg") || lower.endsWith(".jpeg") ||
                    lower.endsWith(".png") || lower.endsWith(".gif") ||
                    lower.endsWith(".bmp");
        });

        if (files != null) {
            Arrays.sort(files, Comparator.comparing(File::getName));
            for (File f : files) {
                images.add(new ImageFile(f));
            }
        }
    }

    public void setFilter(String filter) {
        // Для простоты оставляем без фильтрации
    }

    public ImageFile next() {
        if (images.isEmpty()) return null;
        currentIndex = (currentIndex + 1) % images.size();
        return images.get(currentIndex);
    }

    public ImageFile previous() {
        if (images.isEmpty()) return null;
        currentIndex = (currentIndex - 1 + images.size()) % images.size();
        return images.get(currentIndex);
    }

    public ImageFile first() {
        if (images.isEmpty()) return null;
        currentIndex = 0;
        return images.get(currentIndex);
    }

    public ImageFile last() {
        if (images.isEmpty()) return null;
        currentIndex = images.size() - 1;
        return images.get(currentIndex);
    }

    public int getCurrentIndex() { return images.isEmpty() ? 0 : currentIndex + 1; }
    public int getTotalCount() { return images.size(); }
    public ImageFile getCurrentImage() { return images.isEmpty() ? null : images.get(currentIndex); }
    public boolean hasNext() { return !images.isEmpty(); }
    public void refresh(File folder) { loadImages(folder); }
}