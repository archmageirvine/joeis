package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304815 Solution (a(n)) of the complementary equation a(n) = b(4n) + b(5n); see Comments.
 * @author Gregory Morse
 */
public class A304815 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304815() {
    super(4, 5);
  }
}
