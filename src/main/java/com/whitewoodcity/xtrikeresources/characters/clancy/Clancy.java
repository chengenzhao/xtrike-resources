package com.whitewoodcity.xtrikeresources.characters.clancy;

import io.javafx.whitewoodcity.JsonFile;

public enum Clancy implements JsonFile{
  MUG("mug.json"),
  SPRITE("sprite.json"),
  RUN("run.act"),
  WALK("walk.act"),
  JUMP("jump.act"),
  U_IDLE("uidle.act"),//u stands for upper body actions
  U_ALERT("ualert.act"),
  U_SHOOT("ushoot.act"),
  U_FIRE("ufire.act"),
  L_IDLE("lidle.act"),
  L_WALK("lwalk.act"),//l stands for lower body actions
  L_RUN("lrun.act"),
  L_JUMP("ljump.act")
  ;

  final String fileName;

  Clancy(String fileName) {
    this.fileName = fileName;
  }

  @Override
  public String getFileName() {
    return fileName;
  }
}
