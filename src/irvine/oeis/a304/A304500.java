package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304500 Solution (a(n)) of the system of complementary equations defined in Comments.
 * @author Gregory Morse
 */
public class A304500 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304500() {
    super(Rule.DOUBLE_B, 0);
  }
}
