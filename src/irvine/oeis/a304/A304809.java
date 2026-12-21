package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304809 Solution (a(n)) of the complementary equation a(n) = b(2n) + b(4n) ; see Comments.
 * @author Gregory Morse
 */
public class A304809 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304809() {
    super(2, 4);
  }
}
