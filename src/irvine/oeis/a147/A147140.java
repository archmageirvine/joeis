package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147140 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1000-1100-0110-0011 pattern in any orientation.
 * 1000-1100-0110-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147140 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147140() {
    super(1, "1000-1100-0110-0011", Symmetry.HORIZONTAL);
  }
}
