package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147336 Number of n X n binary arrays symmetric under 90 degree rotation with all ones connected only in a 01000-11100-00111-00010 pattern in any orientation.
 * 01000-11100-00111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147336 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147336() {
    super(1, "01000-11100-00111-00010", Symmetry.QUARTER_TURN);
  }
}
