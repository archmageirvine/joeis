package irvine.oeis.a355;

import irvine.oeis.GreedyWeightMatch;

/**
 * A355504 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, among the decimal digits of n and a(n) (counted with multiplicity) there are as many even digits as odd digits.
 * @author Gregory Morse
 */
public class A355504 extends GreedyWeightMatch {

  private static int weight(long n) {
    int w = 0;
    do {
      final long d = n % 10;
      w += (d & 1) == 0 ? 1 : -1;
      n /= 10;
    } while (n != 0);
    return w;
  }

  /** Construct the sequence. */
  public A355504() {
    super(0, n -> -weight(n), A355504::weight);
  }
}
