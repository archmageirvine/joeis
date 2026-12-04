package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147385 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 10001-11111-00100 pattern in any orientation.
 * 10001-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147385 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147385() {
    super(1, "10001-11111-00100", Symmetry.HORIZONTAL);
  }
}
