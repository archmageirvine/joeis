package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146776 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0010-1010-1111 pattern in any orientation.
 * 0010-1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146776 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146776() {
    super(1, "0010-1010-1111", Symmetry.HORIZONTAL);
  }
}
