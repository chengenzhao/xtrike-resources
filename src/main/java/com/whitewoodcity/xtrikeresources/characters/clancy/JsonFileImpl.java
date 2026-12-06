package com.whitewoodcity.xtrikeresources.characters.clancy;

import io.javafx.whitewoodcity.JsonFile;

public enum JsonFileImpl implements JsonFile {
  MUG("mug.json")
  ;

  private final String fileName;

  JsonFileImpl(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
