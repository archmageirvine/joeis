package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146421 Number of n X n binary arrays with all ones connected only in a 1010-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146421 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146421() {
    super(1, "1010-1111", Symmetry.NONE);
  }
}
