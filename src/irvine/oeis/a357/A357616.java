package irvine.oeis.a357;

import irvine.oeis.GreedyWeightMatch;

/**
 * A357616 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the number of 1's in the ternary expansion of n equals the number of 2's in the ternary expansion of a(n) and vice versa.
 * @author Gregory Morse
 */
public class A357616 extends GreedyWeightMatch {

  private static int count(long n, final int digit) {
    int c = 0;
    while (n != 0) {
      if (n % 3 == digit) {
        ++c;
      }
      n /= 3;
    }
    return c;
  }

  /** Construct the sequence. */
  public A357616() {
    // A long has fewer than 64 ternary digits, so this encodes both counts.
    super(0, n -> 64 * count(n, 1) + count(n, 2), n -> 64 * count(n, 2) + count(n, 1));
  }
}
