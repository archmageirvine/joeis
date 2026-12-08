package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147484 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 11011-01110-00100 pattern in any orientation.
 * 11011-01110-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147484 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147484() {
    super(1, "11011-01110-00100", Symmetry.DIAGONAL, true);
  }
}
