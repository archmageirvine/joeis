package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297293 Solution (c(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297293 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297293() {
    super(Rule.GAP_TWO, 2);
  }
}
