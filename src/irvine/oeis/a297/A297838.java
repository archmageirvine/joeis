package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297838 Solution (a(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297838 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297838() {
    super(Rule.INDEX_GAP, 0);
  }
}
