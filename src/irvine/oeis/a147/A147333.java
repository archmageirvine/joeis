package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147333 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 01000-11100-00111-00010 pattern in any orientation.
 * 01000-11100-00111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147333 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147333() {
    super(1, "01000-11100-00111-00010", Symmetry.HORIZONTAL);
  }
}
