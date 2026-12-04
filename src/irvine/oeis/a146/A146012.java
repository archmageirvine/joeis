package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146012 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 3X3 tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * tee 1,1 1,2 1,3 2,2 3,2 in any orientation.
 * @author Gregory Morse
 */
public class A146012 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146012() {
    super(1, "111-010-010", Symmetry.QUARTER_TURN);
  }
}
