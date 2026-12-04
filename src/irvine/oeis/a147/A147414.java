package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147414 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1001-1111-0110 pattern in any orientation.
 * 1001-1111-0110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147414 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147414() {
    super(1, "1001-1111-0110", Symmetry.HORIZONTAL);
  }
}
