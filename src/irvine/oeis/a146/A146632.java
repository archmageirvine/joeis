package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146632 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1010-1111-0010 pattern in any orientation.
 * 1010-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146632 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146632() {
    super(1, "1010-1111-0010", Symmetry.QUARTER_TURN);
  }
}
