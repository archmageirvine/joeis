package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299638 Solution (c(n)) of the system of 5 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299638 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299638() {
    super(Rule.FOUR, 2);
  }
}
