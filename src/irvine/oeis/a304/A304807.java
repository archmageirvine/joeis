package irvine.oeis.a304;

import irvine.oeis.recur.ComplementaryIndexSum;

/**
 * A304807 Solution (a(n)) of the complementary equation a(n) = b(2n) + b(3n) ; see Comments.
 * @author Gregory Morse
 */
public class A304807 extends ComplementaryIndexSum {

  /** Construct the sequence. */
  public A304807() {
    super(2, 3);
  }
}
