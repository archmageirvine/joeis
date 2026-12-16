package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297292 Solution (b(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297292 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297292() {
    super(Rule.GAP_TWO, 1);
  }
}
