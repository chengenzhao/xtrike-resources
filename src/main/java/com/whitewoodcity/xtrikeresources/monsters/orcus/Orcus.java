package com.whitewoodcity.xtrikeresources.monsters.orcus;

import io.javafx.whitewoodcity.JsonFile;

public enum Orcus implements JsonFile{
  SPRITE("sprite.json"),
  WALK("walk.act"),
  ATTACK("attack.act")
  ;
  final String fileName;

  Orcus(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
