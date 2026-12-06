package com.whitewoodcity.xtrikeresources.characters.yang;

import io.javafx.whitewoodcity.JVGComponent;
import io.javafx.whitewoodcity.JsonFile;
import io.javafx.whitewoodcity.JsonFileImpl;

import java.util.List;

import static com.whitewoodcity.xtrikeresources.characters.yang.Animation.*;
import static com.whitewoodcity.xtrikeresources.characters.yang.Components.*;

public class Yang {
  public static final List<JVGComponent> SPRITE = List.of(RIGHT_HAND, RIGHT_ARM, RIGHT_THIGH, RIGHT_CALF, RIGHT_SHOE, LEFT_THIGH, LEFT_CALF, LEFT_SHOE, RIGHT_SHOULDER, HEAD_TIE, LEFT_BODY, RIGHT_BODY, AIGUILLETTE, LEFT_HAND, LEFT_ARM, EPAULETTES);
  public static final List<JsonFile> SPRITE_ANIMATION = List.of(IDLE);

  //public static final List<JVGComponent> MUG = List.of(RIGHT_SHOULDER_INSIGNIA,LEFT_SHOULDER_INSIGNIA,EAR,COLLAR,FACE,NECK,RIGHT_EYE,LEFT_EYE,HAIR10,HAIR9,HAIR8,HAIR6,HAIR5,HAIR7,HAIR4,HAIR3,HAIR2,HAIR1,GLASSES);
  public static final List<JsonFile> MUG_ANIMAtION = List.of(CALM);

  public static final JsonFile MUG = new JsonFileImpl("mug.json");
}
