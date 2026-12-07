package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147036 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0100-0100-1111-0100 pattern in any orientation.
 * 0100-0100-1111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147036 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147036() {
    super(1, "0100-0100-1111-0100", Symmetry.HORIZONTAL);
  }
}
