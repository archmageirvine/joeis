package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147362 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 01110-11111 pattern in any orientation.
 * only in a 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147362 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147362() {
    super(1, "01110-11111", Symmetry.AXES);
  }
}
