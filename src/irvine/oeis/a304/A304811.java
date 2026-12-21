package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304811 Solution (a(n)) of the complementary equation a(n) = b(2n) + b(5n) ; see Comments.
 * @author Gregory Morse
 */
public class A304811 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304811() {
    super(2, 5);
  }
}
