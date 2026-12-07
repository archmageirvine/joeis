package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146722 Number of n X n binary arrays with all ones connected only in a 1101-0111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A146722 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146722() {
    super(1, "1101-0111", Symmetry.NONE);
  }
}
