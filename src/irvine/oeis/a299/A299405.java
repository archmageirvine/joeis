package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299405 Solution (a(n)) of the system of 5 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299405 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299405() {
    super(Rule.FOUR, 0);
  }
}
