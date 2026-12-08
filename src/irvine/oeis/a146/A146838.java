package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146838 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1001-1111-0100 pattern in any orientation.
 * 1001-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146838 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146838() {
    super(1, "1001-1111-0100", Symmetry.HALF_TURN);
  }
}
