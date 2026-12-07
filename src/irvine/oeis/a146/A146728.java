package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146728 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1101-0111 pattern in any orientation.
 * 1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146728 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146728() {
    super(1, "1101-0111", Symmetry.QUARTER_TURN);
  }
}
