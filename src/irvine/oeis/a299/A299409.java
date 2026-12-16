package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryColumns;

/**
 * A299409 Solution (e(n)) of the system of 5 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299409 extends ComplementaryColumns {

  /** Construct the sequence. */
  public A299409() {
    super(Rule.FOUR, 4);
  }
}
