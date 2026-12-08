package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145942 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 2X2 elbow 1,1 1,2 2,1 in any orientation.
 * elbow 1,1 1,2 2,1 in any orientation.
 * @author Gregory Morse
 */
public class A145942 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145942() {
    super(1, "11-10", Symmetry.HALF_TURN, true);
  }
}
