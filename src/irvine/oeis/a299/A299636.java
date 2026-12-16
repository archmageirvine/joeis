package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299636 Solution (c(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299636 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299636() {
    super(Rule.DOUBLE_PREVIOUS, 2);
  }
}
