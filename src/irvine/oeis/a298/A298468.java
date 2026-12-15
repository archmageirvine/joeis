package irvine.oeis.a298;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A298468
 * @author Gregory Morse
 */
public class A298468 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A298468() {
    super(Rule.PREVIOUS_C, 0);
  }
}
