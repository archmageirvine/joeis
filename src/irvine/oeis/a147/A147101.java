package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147101 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1000-1000-1100-0111 pattern in any orientation.
 * only in a 1000-1000-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147101 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147101() {
    super(1, "1000-1000-1100-0111", Symmetry.AXES);
  }
}
