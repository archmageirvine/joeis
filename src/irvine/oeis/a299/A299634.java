package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299634
 * @author Gregory Morse
 */
public class A299634 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299634() {
    super(Rule.DOUBLE_PREVIOUS, 0);
  }
}
