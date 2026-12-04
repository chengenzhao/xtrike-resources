package com.whitewoodcity.xtrikeresources.characters.yang;

import io.javafx.whitewoodcity.JVGComponent;

public enum Components implements JVGComponent {
  EPAULETTES        ("epaulettes.jvg", 1),
  LEFT_ARM          ("left_arm.jvg", 1),
  LEFT_HAND         ("left_hand.jvg", 2),
  AIGUILLETTE       ("aiguillette.jvg",1),
  RIGHT_BODY        ("right_body.jvg",1),
  LEFT_BODY         ("left_body.jvg",1),
  HEAD_TIE          ("head_tie.jvg",1),
  RIGHT_SHOULDER    ("right_shoulder.jvg",1),
  LEFT_SHOE         ("left_shoe.jvg",3),
  LEFT_CALF         ("left_calf.jvg",2),
  LEFT_THIGH        ("left_thigh.jvg",1),
  RIGHT_SHOE        ("right_shoe.jvg",3),
  RIGHT_CALF        ("right_calf.jvg",2),
  RIGHT_THIGH       ("right_thigh.jvg",1),
  RIGHT_ARM         ("right_arm.jvg",1),
  RIGHT_HAND        ("right_hand.jvg",2),

  //mug
  GLASSES("glasses.jvg",1),
  HAIR1("hair1.jvg",1),
  HAIR2("hair2.jvg",1),
  HAIR3("hair3.jvg",1),
  HAIR4("hair4.jvg",1),
  HAIR7("hair7.jvg",1),
  HAIR5("hair5.jvg",1),
  HAIR6("hair6.jvg",1),
  HAIR8("hair8.jvg",1),
  HAIR9("hair9.jvg",1),
  HAIR10("hair10.jvg",1),
  LEFT_EYE("left_eye.jvg",1),
  RIGHT_EYE("right_eye.jvg",1),
  NECK("neck.jvg",1),
  FACE("face.jvg",1),
  COLLAR("collar.jvg",1),
  EAR("ear.jvg",1),
  LEFT_SHOULDER_INSIGNIA("left_shoulder_insignia.jvg",1),
  RIGHT_SHOULDER_INSIGNIA("right_shoulder_insignia.jvg",1),
  ;

  final String jvg;
  final int rotateNum;

  Components(String jvg, int rotateNum) {
    this.jvg = jvg;
    this.rotateNum = rotateNum;
  }

  public int rotateNum() {
    return rotateNum;
  }

  @Override
  public String getFileName() {
    return jvg;
  }

}
