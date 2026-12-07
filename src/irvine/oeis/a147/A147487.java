package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147487 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 11011-01110-00100 pattern in any orientation.
 * 11011-01110-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147487 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147487() {
    super(1, "11011-01110-00100", Symmetry.QUARTER_TURN);
  }
}
