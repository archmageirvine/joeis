package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146430 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 101-111-101 pattern in any orientation.
 * 101-111-101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146430 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146430() {
    super(1, "101-111-101", Symmetry.HORIZONTAL);
  }
}
