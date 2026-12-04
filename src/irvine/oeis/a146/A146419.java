package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146419 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1000-1111-1000 pattern in any orientation.
 * 1000-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146419 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146419() {
    super(1, "1000-1111-1000", Symmetry.QUARTER_TURN);
  }
}
