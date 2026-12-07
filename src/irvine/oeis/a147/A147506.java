package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147506 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 11110-01111 pattern in any orientation.
 * 11110-01111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147506 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147506() {
    super(1, "11110-01111", Symmetry.HORIZONTAL);
  }
}
