package com.whitewoodcity.xtrikeresources.characters.yang;

import io.javafx.whitewoodcity.JsonFile;

public enum Yang implements JsonFile {
  SPRITE("sprite.json"),
  MUG("mug.json"),
  ;
  final String fileName;

  Yang(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
