package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297466 Solution (c(n)) of the system of 4 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297466 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297466() {
    super(Rule.THREE, 2);
  }
}
