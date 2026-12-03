package irvine.oeis.a147;

import irvine.oeis.NonTouchingPolyominoSequence;

/**
 * A147360 Number of n X n binary arrays with all ones connected only in a 01110-11111 pattern in any orientation.
 * @author Gregory Morse
 */
public class A147360 extends NonTouchingPolyominoSequence {

  /** Construct the sequence. */
  public A147360() {
    super(1, "01110-11111", Symmetry.NONE);
  }
}
