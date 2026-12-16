package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304497 Solution (a(n)) of the system of complementary equations defined in Comments.
 * @author Gregory Morse
 */
public class A304497 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304497() {
    super(Rule.DOUBLE_A, 0);
  }
}
