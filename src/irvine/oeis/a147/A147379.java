package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147379 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 10000-11100-00111-00001 pattern in any orientation.
 * 10000-11100-00111-00001 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147379 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147379() {
    super(1, "10000-11100-00111-00001", Symmetry.DIAGONAL, true);
  }
}
