package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147407 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1001-1001-1111 pattern in any orientation.
 * only in a 1001-1001-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147407 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147407() {
    super(1, "1001-1001-1111", Symmetry.AXES);
  }
}
