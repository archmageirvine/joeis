package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147077 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 10000-11111-10000 pattern in any orientation.
 * only in a 10000-11111-10000 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147077 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147077() {
    super(1, "10000-11111-10000", Symmetry.AXES);
  }
}
