package irvine.oeis.a146;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A146128 Number of n X n binary arrays symmetric under horizontal reflection with all ones connected only in a 3X2 zee 1,1 1,2 1,3 2,3 2,4 in any orientation.
 * zee 1,1 1,2 1,3 2,3 2,4 in any orientation.
 * @author Gregory Morse
 */
public class A146128 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A146128() {
    super(1, "1110-0011", Symmetry.HORIZONTAL);
  }
}
