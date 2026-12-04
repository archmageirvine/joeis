package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146642 Number of n X n binary arrays with all ones connected only in a 1010-1111-1000 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146642 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146642() {
    super(1, "1010-1111-1000", Symmetry.NONE);
  }
}
