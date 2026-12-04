package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147370 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * only in a 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147370 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147370() {
    super(1, "0111-1100-0111", Symmetry.AXES);
  }
}
