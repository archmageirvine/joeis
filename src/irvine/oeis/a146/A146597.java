package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146597 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1000-1111 pattern in any orientation.
 * 1000-1000-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146597 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146597() {
    super(1, "1000-1000-1111", Symmetry.DIAGONAL, true);
  }
}
