package com.whitewoodcity.xtrikeresources.monsters.bones;

import io.javafx.whitewoodcity.JsonFile;

public enum Bones implements JsonFile{
  SPRITE("sprite.json"),
  WALK("walk.act"),
  ATTACK("attack.act")
  ;

  final String fileName;

  Bones(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
