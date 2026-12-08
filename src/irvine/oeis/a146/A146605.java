package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146605 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1111-0001 pattern in any orientation.
 * 1000-1111-0001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146605 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146605() {
    super(1, "1000-1111-0001", Symmetry.DIAGONAL, true);
  }
}
