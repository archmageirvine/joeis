package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147326 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 00100-00100-11111-00100 pattern in any orientation.
 * 00100-00100-11111-00100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147326 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147326() {
    super(1, "00100-00100-11111-00100", Symmetry.HORIZONTAL);
  }
}
