package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146044 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 2X4 tee 1,1 1,2 1,3 2,3 1,4 in any orientation.
 * tee 1,1 1,2 1,3 2,3 1,4 in any orientation.
 * @author Gregory Morse
 */
public class A146044 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146044() {
    super(1, "1111-0010", Symmetry.QUARTER_TURN);
  }
}
