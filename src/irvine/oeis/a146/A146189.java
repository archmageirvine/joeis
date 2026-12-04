package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146189 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 101-111-100 pattern in any orientation.
 * 101-111-100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146189 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146189() {
    super(1, "101-111-100", Symmetry.HORIZONTAL);
  }
}
