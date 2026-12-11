package com.whitewoodcity.xtrikeresources.characters.aarod;

import io.javafx.whitewoodcity.JsonFile;

public enum Aarod implements JsonFile{
  SPRITE("sprite.json"),
//  MUG("mug.json"),
  ;

  final String fileName;

  Aarod(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
