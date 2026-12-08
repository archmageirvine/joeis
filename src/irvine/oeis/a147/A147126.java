package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147126 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 1000-1000-1111-1000 pattern in any orientation.
 * 1000-1000-1111-1000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147126 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147126() {
    super(1, "1000-1000-1111-1000", Symmetry.DIAGONAL, true);
  }
}
