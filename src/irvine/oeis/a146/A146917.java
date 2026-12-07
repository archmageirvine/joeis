package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146917 Number of n X n binary arrays with all ones connected only in a 0110-1111-0110 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146917 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146917() {
    super(1, "0110-1111-0110", Symmetry.NONE);
  }
}
