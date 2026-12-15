package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A304500
 * @author Gregory Morse
 */
public class A304500 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A304500() {
    super(Rule.DOUBLE_B, 0);
  }
}
