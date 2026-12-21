package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325397 Heinz numbers of integer partitions whose k-th differences are weakly decreasing for all k &gt;= 0.
 * @author Gregory Morse
 */
public class A325397 extends HeinzPartitionSequence {

  static boolean monotone(final int[] p, final boolean reverse, final boolean strict) {
    // Reversing the partition changes the sign of odd-order differences.
    boolean increasing = false;
    for (int[] d = p; d.length > 1; d = differences(d, false)) {
      if (!ordered(d, increasing, strict)) {
        return false;
      }
      increasing ^= reverse;
    }
    return true;
  }

  /** Construct the sequence. */
  public A325397() {
    super(true, p -> monotone(p, false, false));
  }
}
