package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147424 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 10101-11111 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A147424 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147424() {
    super(1, "10101-11111", Symmetry.DIAGONAL, true);
  }
}
