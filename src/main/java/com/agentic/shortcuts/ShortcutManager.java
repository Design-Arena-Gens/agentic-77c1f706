package com.agentic.shortcuts;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ShortcutManager {
    private final List<ShortcutEntry> entries;

    public ShortcutManager() {
        this.entries = new ArrayList<>();
    }

    public List<ShortcutEntry> getEntries() {
        return entries;
    }

    public void addShortcut(ShortcutEntry entry) {
        if (entry.getId() == null) {
            entry.setId(UUID.randomUUID());
        }
        entries.add(entry);
    }

    public boolean updateShortcut(ShortcutEntry entry) {
        if (entry.getId() == null) {
            return false;
        }
        for (int i = 0; i < entries.size(); i++) {
            if (entry.getId().equals(entries.get(i).getId())) {
                entries.set(i, entry);
                return true;
            }
        }
        return false;
    }

    public boolean deleteShortcut(UUID id) {
        return entries.removeIf(e -> id != null && id.equals(e.getId()));
    }

    public String findExpansion(String textToMatch) {
        if (textToMatch == null) {
            return null;
        }
        for (ShortcutEntry entry : entries) {
            String pattern = String.valueOf(entry.getKeyword()) + String.valueOf(entry.getCommand());
            if (textToMatch.equals(pattern)) {
                return entry.getExpansionText();
            }
        }
        return null;
    }
}
