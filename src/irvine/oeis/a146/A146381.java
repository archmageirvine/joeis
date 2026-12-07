package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146381 Number of n X n binary arrays with all ones connected only in a 0110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146381 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146381() {
    super(1, "0110-1111", Symmetry.NONE);
  }
}
