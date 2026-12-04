package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146995 Number of n X n binary arrays with all ones connected only in a 00100-00100-11111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146995 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146995() {
    super(1, "00100-00100-11111", Symmetry.NONE);
  }
}
