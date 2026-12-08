package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146392 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1100-0111 pattern in any orientation.
 * 1000-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146392 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146392() {
    super(1, "1000-1100-0111", Symmetry.DIAGONAL, true);
  }
}
