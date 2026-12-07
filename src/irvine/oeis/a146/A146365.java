package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146365 Number of n X n binary arrays with all ones connected only in a 0100-1111-0010 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146365 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146365() {
    super(1, "0100-1111-0010", Symmetry.NONE);
  }
}
