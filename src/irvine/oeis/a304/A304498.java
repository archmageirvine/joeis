package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304498 Solution (b(n)) of the system of complementary equations defined in Comments.
 * @author Gregory Morse
 */
public class A304498 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304498() {
    super(Rule.DOUBLE_A, 1);
  }
}
