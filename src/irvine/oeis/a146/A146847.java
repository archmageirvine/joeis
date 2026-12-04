package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146847 Number of n X n binary arrays with all ones connected only in a 1100-1111-0001 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146847 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146847() {
    super(1, "1100-1111-0001", Symmetry.NONE);
  }
}
