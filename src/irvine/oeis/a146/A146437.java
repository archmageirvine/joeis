package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146437 Number of n X n binary arrays with all ones connected only in a 1100-0100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146437 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146437() {
    super(1, "1100-0100-0111", Symmetry.NONE);
  }
}
