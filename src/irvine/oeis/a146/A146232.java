package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146232 Number of n X n binary arrays with all ones connected only in a 110-111-001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146232 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146232() {
    super(1, "110-111-001", Symmetry.NONE);
  }
}
