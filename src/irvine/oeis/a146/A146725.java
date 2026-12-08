package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146725 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1101-0111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A146725 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146725() {
    super(1, "1101-0111", Symmetry.DIAGONAL, true);
  }
}
