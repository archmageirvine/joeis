package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146645 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1010-1111-1000 pattern in any orientation.
 * 1010-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146645 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146645() {
    super(1, "1010-1111-1000", Symmetry.DIAGONAL, true);
  }
}
