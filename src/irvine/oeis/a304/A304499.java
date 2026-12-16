package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304499 Solution (c(n)) of the system of complementary equations defined in Comments.
 * @author Gregory Morse
 */
public class A304499 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304499() {
    super(Rule.DOUBLE_A, 2);
  }
}
