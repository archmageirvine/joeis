package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304502
 * @author Gregory Morse
 */
public class A304502 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304502() {
    super(Rule.DOUBLE_B, 2);
  }
}
