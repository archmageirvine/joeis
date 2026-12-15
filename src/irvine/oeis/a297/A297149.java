package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297149
 * @author Gregory Morse
 */
public class A297149 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297149() {
    super(Rule.PREVIOUS_SUM, 2);
  }
}
