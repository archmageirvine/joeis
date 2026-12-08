package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147431 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1010-1111-0101 pattern in any orientation.
 * 1010-1111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147431 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147431() {
    super(1, "1010-1111-0101", Symmetry.DIAGONAL, true);
  }
}
