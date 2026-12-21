package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304803 Solution (a(n)) of the complementary equation a(n) = b(n) + b(4n); see Comments.
 * @author Gregory Morse
 */
public class A304803 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304803() {
    super(1, 4);
  }
}
