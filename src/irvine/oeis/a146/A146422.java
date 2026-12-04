package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146422 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1010-1111 pattern in any orientation.
 * 1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146422 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146422() {
    super(1, "1010-1111", Symmetry.HORIZONTAL);
  }
}
