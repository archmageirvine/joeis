package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304801 Solution (a(n)) of the complementary equation a(n) = b(n) + b(3n); see Comments.
 * @author Gregory Morse
 */
public class A304801 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304801() {
    super(1, 3);
  }
}
