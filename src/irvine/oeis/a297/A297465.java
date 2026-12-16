package irvine.oeis.a297;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A297465 Solution (b(n)) of the system of 4 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A297465 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A297465() {
    super(Rule.THREE, 1);
  }
}
