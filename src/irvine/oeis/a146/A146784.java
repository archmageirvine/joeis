package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146784 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0100-1100-1111 pattern in any orientation.
 * 0100-1100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146784 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146784() {
    super(1, "0100-1100-1111", Symmetry.HORIZONTAL);
  }
}
