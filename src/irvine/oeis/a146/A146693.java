package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146693 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-1100-0111 pattern in any orientation.
 * 1100-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146693 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146693() {
    super(1, "1100-1100-0111", Symmetry.DIAGONAL, true);
  }
}
