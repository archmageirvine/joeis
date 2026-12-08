package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146601 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1000-1000-1111 pattern in any orientation.
 * 1000-1000-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146601 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146601() {
    super(1, "1000-1000-1111", Symmetry.HALF_TURN);
  }
}
