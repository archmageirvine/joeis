package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146797 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 0110-0100-1111 pattern in any orientation.
 * 0110-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146797 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146797() {
    super(1, "0110-0100-1111", Symmetry.QUARTER_TURN);
  }
}
