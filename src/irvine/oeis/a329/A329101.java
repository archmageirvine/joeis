package irvine.oeis.a329;

import irvine.oeis.GreedyWeightMatch;

/**
 * A329101 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the number of 1's in the base 4 expansion of n equals the number of 2's in the base 4 expansion of a(n).
 * @author Gregory Morse
 */
public class A329101 extends GreedyWeightMatch {

  private static int count(long n, final int digit) {
    int count = 0;
    while (n != 0) {
      if ((n & 3) == digit) {
        ++count;
      }
      n >>>= 2;
    }
    return count;
  }

  /** Construct the sequence. */
  public A329101() {
    super(0, n -> count(n, 1), n -> count(n, 2));
  }
}
