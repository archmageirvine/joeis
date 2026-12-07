package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146052 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 2X2 block with tail 1,1 1,2 1,3 2,2 2,3 in any orientation.
 * block with tail 1,1 1,2 1,3 2,2 2,3 in any orientation.
 * @author Gregory Morse
 */
public class A146052 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146052() {
    super(1, "111-011", Symmetry.QUARTER_TURN);
  }
}
