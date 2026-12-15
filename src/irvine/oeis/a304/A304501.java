package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304501
 * @author Gregory Morse
 */
public class A304501 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304501() {
    super(Rule.DOUBLE_B, 1);
  }
}
