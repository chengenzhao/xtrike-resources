package com.whitewoodcity.xtrikeresources.monsters.dullahan;

import io.javafx.whitewoodcity.JsonFile;

public enum Dullahan implements JsonFile{
  SPRITE("sprite.json"),
  ;
  final String fileName;

  Dullahan(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
