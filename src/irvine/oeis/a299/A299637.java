package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299637 Solution (b(n)) of the system of 5 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299637 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299637() {
    super(Rule.FOUR, 1);
  }
}
