package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147141 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1000-1100-0110-0011 pattern in any orientation.
 * only in a 1000-1100-0110-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147141 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147141() {
    super(1, "1000-1100-0110-0011", Symmetry.AXES);
  }
}
