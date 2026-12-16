package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297291 Solution (a(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297291 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297291() {
    super(Rule.GAP_TWO, 0);
  }
}
