package irvine.oeis.a299;

import irvine.oeis.recur.ComplementaryPair;

/**
 * A299496 Solution a( ) of the complementary equation a(n) = b(n-1) + b(n-2) + b(n-3), where a(0) = 3, a(1) = 4, a(2) = 5; see Comments.
 * @author Gregory Morse
 */
public class A299496 extends ComplementaryPair {
  /** Construct the sequence. */
  public A299496() {
    this(false);
  }

  /**
   * Choose the published column.
   * @param second true to return the terms of the second column
   */
  protected A299496(final boolean second) {
    // Both published columns use b(2) = 3, not b(2) = 6.
    super(new int[] {3, 4, 5}, new int[] {1, 2, 3}, second,
      (n, a, b) -> b.apply(n - 1).add(b.apply(n - 2)).add(b.apply(n - 3)));
  }
}
