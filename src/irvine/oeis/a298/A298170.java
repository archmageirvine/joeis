package irvine.oeis.a298;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A298170 Solution (b(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A298170 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A298170() {
    super(Rule.INDEX_GAP, 1);
  }
}
