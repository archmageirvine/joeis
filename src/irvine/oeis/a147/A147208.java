package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147208 Number of n X n binary arrays symmetric under 180 degree rotation with all ones connected only in a 1100-0101-0111 pattern in any orientation.
 * 1100-0101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147208 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147208() {
    super(1, "1100-0101-0111", Symmetry.HALF_TURN);
  }
}
