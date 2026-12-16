package irvine.oeis.a298;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A298418 Solution (c(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A298418 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A298418() {
    super(Rule.INDEX_GAP, 2);
  }
}
