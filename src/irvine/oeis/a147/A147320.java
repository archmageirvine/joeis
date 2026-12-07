package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147320 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 00100-00100-00100-11111 pattern in any orientation.
 * only in a 00100-00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147320 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147320() {
    super(1, "00100-00100-00100-11111", Symmetry.AXES);
  }
}
