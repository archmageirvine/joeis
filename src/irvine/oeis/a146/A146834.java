package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146834 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1001-1111-0100 pattern in any orientation.
 * 1001-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146834 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146834() {
    super(1, "1001-1111-0100", Symmetry.DIAGONAL, true);
  }
}
