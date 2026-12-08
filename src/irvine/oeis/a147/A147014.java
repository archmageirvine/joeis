package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147014 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 01000-11111-00010 pattern in any orientation.
 * 01000-11111-00010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147014 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147014() {
    super(1, "01000-11111-00010", Symmetry.DIAGONAL, true);
  }
}
