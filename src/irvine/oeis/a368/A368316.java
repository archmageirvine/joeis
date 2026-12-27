package irvine.oeis.a368;

import irvine.oeis.transform.TernaryGreedyPermutation;

/**
 * A368316 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, a(n) and Sum_{k = 0..n-1} a(k) can be added without carries in balanced ternary.
 * @author Gregory Morse
 */
public class A368316 extends TernaryGreedyPermutation {

  /** Construct the sequence. */
  public A368316() {
    super(2);
  }
}
