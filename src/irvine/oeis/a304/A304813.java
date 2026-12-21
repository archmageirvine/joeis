package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304813 Solution (a(n)) of the complementary equation a(n) = b(3n) + b(5n); see Comments.
 * @author Gregory Morse
 */
public class A304813 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304813() {
    super(3, 5);
  }
}
