package irvine.oeis.a341;

import irvine.oeis.GreedyWeightMatch;

/**
 * A341911 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the number of ones in the binary expansion of n equals the number of runs in the binary expansion of a(n).
 * @author Gregory Morse
 */
public class A341911 extends GreedyWeightMatch {

  /** Construct the sequence. */
  public A341911() {
    super(0, Long::bitCount, n -> Long.bitCount(n ^ (n >>> 1)));
  }
}
