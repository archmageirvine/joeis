package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146603 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1000-1111-0001 pattern in any orientation.
 * 1000-1111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146603 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146603() {
    super(1, "1000-1111-0001", Symmetry.HORIZONTAL);
  }
}
