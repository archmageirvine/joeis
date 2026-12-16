package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299634 Solution (a(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299634 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299634() {
    super(Rule.DOUBLE_PREVIOUS, 0);
  }
}
