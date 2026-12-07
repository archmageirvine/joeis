package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147319 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 00100-00100-00100-11111 pattern in any orientation.
 * 00100-00100-00100-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147319 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147319() {
    super(1, "00100-00100-00100-11111", Symmetry.HORIZONTAL);
  }
}
