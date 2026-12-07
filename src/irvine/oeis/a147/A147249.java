package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147249 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 11100-00100-00111 pattern in any orientation.
 * only in a 11100-00100-00111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147249 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147249() {
    super(1, "11100-00100-00111", Symmetry.AXES);
  }
}
