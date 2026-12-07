package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146931 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 1001-1111-1001 pattern in any orientation.
 * 1001-1111-1001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146931 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146931() {
    super(1, "1001-1111-1001", Symmetry.QUARTER_TURN);
  }
}
