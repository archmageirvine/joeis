package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146799 Number of n X n binary arrays with all 1's connected only in a 0110-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146799 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146799() {
    super(1, "0110-1100-0111", Symmetry.NONE);
  }
}
