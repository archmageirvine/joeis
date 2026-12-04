package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146739 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1110-1111 pattern in any orientation.
 * 1110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146739 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146739() {
    super(1, "1110-1111", Symmetry.HORIZONTAL);
  }
}
