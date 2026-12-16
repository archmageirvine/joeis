package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299635 Solution (b(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299635 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299635() {
    super(Rule.DOUBLE_PREVIOUS, 1);
  }
}
