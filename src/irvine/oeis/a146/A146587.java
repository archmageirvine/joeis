package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146587 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0110-1111-0100 pattern in any orientation.
 * 0110-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146587 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146587() {
    super(1, "0110-1111-0100", Symmetry.HORIZONTAL);
  }
}
