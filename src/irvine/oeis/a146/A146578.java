package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146578 Number of n X n binary arrays with all ones connected only in a 0100-1100-0111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146578 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146578() {
    super(1, "0100-1100-0111", Symmetry.NONE);
  }
}
