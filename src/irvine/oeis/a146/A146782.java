package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146782 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 0010-1010-1111 pattern in any orientation.
 * 0010-1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146782 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146782() {
    super(1, "0010-1010-1111", Symmetry.HALF_TURN);
  }
}
