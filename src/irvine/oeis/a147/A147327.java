package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147327 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 00100-00100-11111-00100 pattern in any orientation.
 * only in a 00100-00100-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147327 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147327() {
    super(1, "00100-00100-11111-00100", Symmetry.AXES);
  }
}
