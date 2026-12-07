package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147012 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 01000-11111-00010 pattern in any orientation.
 * 01000-11111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147012 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147012() {
    super(1, "01000-11111-00010", Symmetry.HORIZONTAL);
  }
}
