package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147203 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 1100-0101-0111 pattern in any orientation.
 * only in a 1100-0101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147203 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147203() {
    super(1, "1100-0101-0111", Symmetry.AXES);
  }
}
