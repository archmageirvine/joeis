package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147173 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1111-0010-0010 pattern in any orientation.
 * 1000-1111-0010-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147173 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147173() {
    super(1, "1000-1111-0010-0010", Symmetry.DIAGONAL, true);
  }
}
