package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147250 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 11100-00100-00111 pattern in any orientation.
 * 11100-00100-00111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147250 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147250() {
    super(1, "11100-00100-00111", Symmetry.DIAGONAL, true);
  }
}
