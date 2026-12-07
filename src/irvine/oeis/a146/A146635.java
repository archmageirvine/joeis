package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146635 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1010-1111-0100 pattern in any orientation.
 * 1010-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146635 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146635() {
    super(1, "1010-1111-0100", Symmetry.HORIZONTAL);
  }
}
