package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147069 Number of n X n binary arrays symmetric under horizontal and vertical reflection with all ones connected only in a 10000-11111-00001 pattern in any orientation.
 * only in a 10000-11111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147069 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147069() {
    super(1, "10000-11111-00001", Symmetry.AXES);
  }
}
