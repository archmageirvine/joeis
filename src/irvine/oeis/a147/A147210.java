package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147210 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-0111-0011 pattern in any orientation.
 * 1100-0111-0011 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147210 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147210() {
    super(1, "1100-0111-0011", Symmetry.HORIZONTAL);
  }
}
