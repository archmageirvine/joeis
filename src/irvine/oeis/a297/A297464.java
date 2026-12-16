package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297464 Solution (a(n)) of the system of 4 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297464 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297464() {
    super(Rule.THREE, 0);
  }
}
