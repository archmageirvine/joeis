package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146850 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-1111-0001 pattern in any orientation.
 * 1100-1111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146850 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146850() {
    super(1, "1100-1111-0001", Symmetry.DIAGONAL, true);
  }
}
