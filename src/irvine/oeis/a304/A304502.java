package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304502 Solution (c(n)) of the system of complementary equations defined in Comments.
 * @author Gregory Morse
 */
public class A304502 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304502() {
    super(Rule.DOUBLE_B, 2);
  }
}
