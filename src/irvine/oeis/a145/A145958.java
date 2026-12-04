package irvine.oeis.a145;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A145958 Number of n X n binary arrays symmetric under 90-degree rotation with all ones connected only in a zee 1,1 1,2 2,2 2,3 in any orientation.
 * 1,1 1,2 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A145958 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A145958() {
    super(1, "110-011", Symmetry.QUARTER_TURN);
  }
}
