package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146459 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1100-0111-0010 pattern in any orientation.
 * 1100-0111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146459 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146459() {
    super(1, "1100-0111-0010", Symmetry.QUARTER_TURN);
  }
}
