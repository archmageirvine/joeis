package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146171 Number of n X n binary arrays with all ones connected only in a 110-100-111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146171 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146171() {
    super(1, "110-100-111", Symmetry.NONE);
  }
}
