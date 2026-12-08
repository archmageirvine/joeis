package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147188 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 11000-01110-00011 pattern in any orientation.
 * 11000-01110-00011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147188 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147188() {
    super(1, "11000-01110-00011", Symmetry.DIAGONAL, true);
  }
}
