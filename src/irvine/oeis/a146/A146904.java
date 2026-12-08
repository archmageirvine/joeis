package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146904 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0010-1110-0111-0100 pattern in any orientation.
 * 0010-1110-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146904 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146904() {
    super(1, "0010-1110-0111-0100", Symmetry.DIAGONAL, true);
  }
}
