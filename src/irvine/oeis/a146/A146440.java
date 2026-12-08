package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146440 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0100-0111 pattern in any orientation.
 * 1100-0100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146440 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146440() {
    super(1, "1100-0100-0111", Symmetry.DIAGONAL, true);
  }
}
