package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147224 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 11011-01110 pattern in any orientation.
 * 11011-01110 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147224 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147224() {
    super(1, "11011-01110", Symmetry.HORIZONTAL);
  }
}
