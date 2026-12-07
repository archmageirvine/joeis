package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147415 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1001-1111-0110 pattern in any orientation.
 * only in a 1001-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147415 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147415() {
    super(1, "1001-1111-0110", Symmetry.AXES);
  }
}
