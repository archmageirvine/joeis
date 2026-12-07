package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147225 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 11011-01110 pattern in any orientation.
 * only in a 11011-01110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147225 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147225() {
    super(1, "11011-01110", Symmetry.AXES);
  }
}
