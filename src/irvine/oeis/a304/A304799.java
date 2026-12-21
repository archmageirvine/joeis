package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304799 Solution (a(n)) of the complementary equation a(n) = b(n) + b(2n); see Comments.
 * @author Gregory Morse
 */
public class A304799 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304799() {
    super(1, 2);
  }
}
