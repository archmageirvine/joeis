package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146805 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0110-1100-0111 pattern in any orientation.
 * 0110-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146805 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146805() {
    super(1, "0110-1100-0111", Symmetry.QUARTER_TURN);
  }
}
