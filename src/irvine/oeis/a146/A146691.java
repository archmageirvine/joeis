package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146691 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 1100-1100-0111 pattern in any orientation.
 * 1100-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146691 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146691() {
    super(1, "1100-1100-0111", Symmetry.HORIZONTAL);
  }
}
