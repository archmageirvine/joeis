package irvine.oeis.a267;

import irvine.oeis.QToothpickSequence;

/**
 * A267694 Q-toothpick sequence in the first quadrant starting with two Q-toothpicks centered at (1,1). The endpoints of the left hand Q-toothpick are at (0,1) and (1,2). The endpoints of the right hand Q-toothpick are at (1,0) and (2,1). With a(0) = 0.
 * endpoints of the left hand Q-toothpick are at (0,1) and (1,2). The endpoints of the right hand Q-toothpick are at
 * (1,0) and (2,1). With a(0) = 0.
 * @author Gregory Morse
 */
public class A267694 extends QToothpickSequence {

  /** Construct the sequence. */
  public A267694() {
    super(Seed.ADJACENT, Mode.COUNT);
  }
}
