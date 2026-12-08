package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146400 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1111-0010 pattern in any orientation.
 * 1000-1111-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146400 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146400() {
    super(1, "1000-1111-0010", Symmetry.DIAGONAL, true);
  }
}
