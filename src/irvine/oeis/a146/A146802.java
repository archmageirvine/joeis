package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146802 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0110-1100-0111 pattern in any orientation.
 * 0110-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146802 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146802() {
    super(1, "0110-1100-0111", Symmetry.DIAGONAL, true);
  }
}
