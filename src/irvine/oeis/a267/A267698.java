package irvine.oeis.a267;

import irvine.oeis.QToothpickSequence;

/**
 * A267698 Q-toothpick sequence in the first quadrant starting with two Q-toothpicks centered at (1,3) and (3,1) respectively. The endpoints of the left hand Q-toothpick are at (0,3) and (1,4). The endpoints of the right hand Q-toothpick are at (3,0) and (4,1). With a(0) = 0.
 * respectively. The endpoints of the left hand Q-toothpick are at (0,3) and (1,4). The endpoints of the right hand
 * Q-toothpick are at (3,0) and (4,1). With a(0) = 0.
 * @author Gregory Morse
 */
public class A267698 extends QToothpickSequence {

  /** Construct the sequence. */
  public A267698() {
    super(Seed.SEPARATED, Mode.COUNT);
  }
}
