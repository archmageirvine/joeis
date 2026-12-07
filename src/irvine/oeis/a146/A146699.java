package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146699 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-1111-0010 pattern in any orientation.
 * 1100-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146699 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146699() {
    super(1, "1100-1111-0010", Symmetry.HORIZONTAL);
  }
}
