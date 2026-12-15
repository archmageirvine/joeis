package irvine.oeis.a296;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A296502
 * @author Gregory Morse
 */
public class A296502 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A296502() {
    super(Rule.PREVIOUS_SUM, 1);
  }
}
