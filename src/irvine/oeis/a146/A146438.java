package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146438 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-0100-0111 pattern in any orientation.
 * 1100-0100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146438 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146438() {
    super(1, "1100-0100-0111", Symmetry.HORIZONTAL);
  }
}
