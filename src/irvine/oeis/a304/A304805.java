package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304805 Solution (a(n)) of the complementary equation a(n) = b(n) + b(5n) ; see Comments.
 * @author Gregory Morse
 */
public class A304805 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304805() {
    super(1, 5);
  }
}
