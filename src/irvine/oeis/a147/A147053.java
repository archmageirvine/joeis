package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147053 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 0100-1101-0111 pattern in any orientation.
 * only in a 0100-1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147053 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147053() {
    super(1, "0100-1101-0111", Symmetry.AXES);
  }
}
