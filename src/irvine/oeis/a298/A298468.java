package irvine.oeis.a298;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A298468 Solution (aa(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A298468 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A298468() {
    super(Rule.PREVIOUS_C, 0);
  }
}
