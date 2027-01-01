package irvine.oeis.a352;

import irvine.oeis.GreedyWeightMatch;

/**
 * A352760 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, among the ternary digits of n and a(n) (counted with multiplicity) there are as many 1's as 2's.
 * @author Gregory Morse
 */
public class A352760 extends GreedyWeightMatch {

  private static int weight(long n) {
    int w = 0;
    do {
      final long d = n % 3;
      w += d == 0 ? 0 : d == 1 ? 1 : -1;
      n /= 3;
    } while (n != 0);
    return w;
  }

  /** Construct the sequence. */
  public A352760() {
    super(0, n -> -weight(n), A352760::weight);
  }
}
