package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147438 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1010-1111-1010 pattern in any orientation.
 * only in a 1010-1111-1010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147438 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147438() {
    super(1, "1010-1111-1010", Symmetry.AXES);
  }
}
