package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147052 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0100-1101-0111 pattern in any orientation.
 * 0100-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147052 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147052() {
    super(1, "0100-1101-0111", Symmetry.HORIZONTAL);
  }
}
