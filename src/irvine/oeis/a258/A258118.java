package irvine.oeis.a258;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A258118 Triangle T(n,k) in which the n-th row lists in increasing order the Heinz numbers of all complete partitions of n.
 * @author Gregory Morse
 */
public class A258118 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A258118() {
    super(0, Order.HEINZ, 0, 1, A258118::complete);
  }

  private static boolean complete(final int[] p) {
    long coverage = 0;
    for (int k = p.length - 1; k >= 0; --k) {
      if (p[k] > coverage + 1) {
        return false;
      }
      coverage += p[k];
    }
    return true;
  }
}
