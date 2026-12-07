package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146682 Number of n X n binary arrays with all ones connected only in a 1100-1000-1111 pattern in any orientation.
 * orientation.
 * @author Gregory Morse
 */
public class A146682 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146682() {
    super(1, "1100-1000-1111", Symmetry.NONE);
  }
}
