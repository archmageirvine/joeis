package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146920 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0110-1111-0110 pattern in any orientation.
 * 0110-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146920 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146920() {
    super(1, "0110-1111-0110", Symmetry.DIAGONAL, true);
  }
}
