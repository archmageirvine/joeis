package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147248 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 11100-00100-00111 pattern in any orientation.
 * 11100-00100-00111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147248 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147248() {
    super(1, "11100-00100-00111", Symmetry.HORIZONTAL);
  }
}
