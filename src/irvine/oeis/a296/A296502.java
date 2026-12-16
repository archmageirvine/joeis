package irvine.oeis.a296;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A296502 Solution (b(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A296502 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A296502() {
    super(Rule.PREVIOUS_SUM, 1);
  }
}
