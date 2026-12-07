package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146272 Number of n X n binary arrays with all ones connected only in a 110-111-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146272 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146272() {
    super(1, "110-111-111", Symmetry.NONE);
  }
}
