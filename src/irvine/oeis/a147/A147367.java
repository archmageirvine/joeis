package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147367 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 01110-11111 pattern in any orientation.
 * 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147367 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147367() {
    super(1, "01110-11111", Symmetry.HALF_TURN);
  }
}
