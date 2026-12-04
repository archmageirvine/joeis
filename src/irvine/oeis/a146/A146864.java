package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146864 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1101-1111 pattern in any orientation.
 * 1101-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146864 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146864() {
    super(1, "1101-1111", Symmetry.HORIZONTAL);
  }
}
