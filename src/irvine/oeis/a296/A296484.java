package irvine.oeis.a296;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A296484 Solution (a(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A296484 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A296484() {
    super(Rule.PREVIOUS_SUM, 0);
  }
}
