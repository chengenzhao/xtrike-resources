package com.whitewoodcity.xtrikeresources.empire.soldier;

import io.javafx.whitewoodcity.JsonFile;

public enum Soldier implements JsonFile {
    SPRITE("sprite.json"),
    WALK("walk.act"),
    THRUST("thrust.act")
    ;
    final String fileName;

    Soldier(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String getFileName() {
        return fileName;
    }
}
