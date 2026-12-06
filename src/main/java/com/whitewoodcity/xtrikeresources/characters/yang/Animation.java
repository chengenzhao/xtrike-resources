package com.whitewoodcity.xtrikeresources.characters.yang;

import io.javafx.whitewoodcity.JsonFile;

public enum Animation implements JsonFile {
  CALM("calm.act"),
  IDLE("idle.act");

  final String filename;

  Animation(String filename) {
    this.filename = filename;
  }

  @Override
  public String getFileName() {
    return filename;
  }

}
