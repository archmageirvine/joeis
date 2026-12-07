package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147332 Number of n X n binary arrays with all ones connected only in a 01000-11100-00111-00010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A147332 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147332() {
    super(1, "01000-11100-00111-00010", Symmetry.NONE);
  }
}
