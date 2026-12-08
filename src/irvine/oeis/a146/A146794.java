package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146794 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0110-0100-1111 pattern in any orientation.
 * 0110-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146794 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146794() {
    super(1, "0110-0100-1111", Symmetry.DIAGONAL);
  }
}
