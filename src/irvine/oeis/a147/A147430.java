package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147430 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1010-1111-0101 pattern in any orientation.
 * only in a 1010-1111-0101 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147430 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147430() {
    super(1, "1010-1111-0101", Symmetry.AXES);
  }
}
