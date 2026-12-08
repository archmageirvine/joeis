package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146940 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1111-1111 pattern in any orientation.
 * 1111-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146940 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146940() {
    super(1, "1111-1111", Symmetry.HALF_TURN);
  }
}
