package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147369 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0111-1100-0111 pattern in any orientation.
 * 0111-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147369 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147369() {
    super(1, "0111-1100-0111", Symmetry.HORIZONTAL);
  }
}
