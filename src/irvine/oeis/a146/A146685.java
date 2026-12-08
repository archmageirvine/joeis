package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146685 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-1000-1111 pattern in any orientation.
 * 1100-1000-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146685 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146685() {
    super(1, "1100-1000-1111", Symmetry.DIAGONAL, true);
  }
}
