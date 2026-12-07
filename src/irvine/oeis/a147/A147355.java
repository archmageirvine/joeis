package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147355 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 0110-0110-1111 pattern in any orientation.
 * only in a 0110-0110-1111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147355 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147355() {
    super(1, "0110-0110-1111", Symmetry.AXES);
  }
}
