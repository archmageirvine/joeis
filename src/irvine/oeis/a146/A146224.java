package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146224 Number of n X n binary arrays with all ones connected only in a 1100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146224 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146224() {
    super(1, "1100-1111", Symmetry.NONE);
  }
}
