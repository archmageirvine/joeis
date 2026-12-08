package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146653 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1100-0100-1111 pattern in any orientation.
 * 1100-0100-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146653 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146653() {
    super(1, "1100-0100-1111", Symmetry.DIAGONAL, true);
  }
}
