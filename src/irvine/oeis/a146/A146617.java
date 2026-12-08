package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146617 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1111-0110 pattern in any orientation.
 * 1000-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146617 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146617() {
    super(1, "1000-1111-0110", Symmetry.HALF_TURN);
  }
}
