package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146055 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 2X3 U in any orientation.
 * U in any orientation.
 * @author Gregory Morse
 */
public class A146055 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146055() {
    super(1, "101-111", Symmetry.HORIZONTAL);
  }
}
