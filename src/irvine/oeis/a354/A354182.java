package irvine.oeis.a354;

import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A354182 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the binary expansions of n and n + a(n) have no 1's in common.
 * @author Gregory Morse
 */
public class A354182 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A354182() {
    super(0, 0);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return (n & ((long) n + k)) == 0;
  }
}
