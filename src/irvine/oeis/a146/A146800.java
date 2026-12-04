package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146800 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 0110-1100-0111 pattern in any orientation.
 * 0110-1100-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146800 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146800() {
    super(1, "0110-1100-0111", Symmetry.HORIZONTAL);
  }
}
