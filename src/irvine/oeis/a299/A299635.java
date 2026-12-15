package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299635
 * @author Gregory Morse
 */
public class A299635 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299635() {
    super(Rule.DOUBLE_PREVIOUS, 1);
  }
}
