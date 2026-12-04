package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147377 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 10000-11100-00111-00001 pattern in any orientation.
 * 10000-11100-00111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147377 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147377() {
    super(1, "10000-11100-00111-00001", Symmetry.HORIZONTAL);
  }
}
