package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145932 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a tee 1,1 1,2 1,3 2,2 in any orientation.
 * 1,1 1,2 1,3 2,2 in any orientation.
 * @author Gregory Morse
 */
public class A145932 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145932() {
    super(1, "111-010", Symmetry.HALF_TURN, true);
  }
}
