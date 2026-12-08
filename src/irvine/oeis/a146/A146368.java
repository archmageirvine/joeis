package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146368 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0100-1111-0010 pattern in any orientation.
 * 0100-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146368 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146368() {
    super(1, "0100-1111-0010", Symmetry.DIAGONAL, true);
  }
}
