package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147156 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1000-1100-0111-0100 pattern in any orientation.
 * 1000-1100-0111-0100 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147156 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147156() {
    super(1, "1000-1100-0111-0100", Symmetry.HORIZONTAL);
  }
}
