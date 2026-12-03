package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146738 Number of n X n binary arrays with all ones connected only in a 1110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146738 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146738() {
    super(1, "1110-1111", Symmetry.NONE);
  }
}
