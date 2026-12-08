package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147226 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 11011-01110 pattern in any orientation.
 * pattern in any orientation.
 * @author Gregory Morse
 */
public class A147226 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147226() {
    super(1, "11011-01110", Symmetry.DIAGONAL, true);
  }
}
