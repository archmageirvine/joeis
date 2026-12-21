package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325467 Heinz numbers of integer partitions y such that the k-th differences of y are distinct (independently) for all k &gt;= 0.
 * @author Gregory Morse
 */
public class A325467 extends HeinzPartitionSequence {

  private static boolean allDistinct(final int[] p) {
    for (int[] d = p; d.length > 1; d = differences(d, false)) {
      if (!distinct(d)) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A325467() {
    super(true, p -> allDistinct(p));
  }
}
