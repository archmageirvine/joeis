package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147341 Number of n X n binary arrays symmetric about main diagonal with all ones connected only in a 0100-0100-1111-0010-0010 pattern in any orientation.
 * 0100-0100-1111-0010-0010 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147341 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147341() {
    super(1, "0100-0100-1111-0010-0010", Symmetry.DIAGONAL);
  }
}
