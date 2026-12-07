package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146651 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-0100-1111 pattern in any orientation.
 * 1100-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146651 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146651() {
    super(1, "1100-0100-1111", Symmetry.HORIZONTAL);
  }
}
