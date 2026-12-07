package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147423 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 10101-11111 pattern in any orientation.
 * only in a 10101-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147423 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147423() {
    super(1, "10101-11111", Symmetry.AXES);
  }
}
