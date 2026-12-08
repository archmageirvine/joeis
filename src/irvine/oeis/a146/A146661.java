package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146661 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0111-0001 pattern in any orientation.
 * 1100-0111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146661 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146661() {
    super(1, "1100-0111-0001", Symmetry.DIAGONAL, true);
  }
}
