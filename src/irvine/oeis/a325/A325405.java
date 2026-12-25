package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325405 Heinz numbers of integer partitions y such that the k-th differences of y are distinct for all k &gt;= 0 and are disjoint from the i-th differences for i != k.
 * @author Gregory Morse
 */
public class A325405 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325405() {
    super(true, A325405::accept);
  }

  private static boolean accept(final int[] p) {
    final Set<Integer> seen = new HashSet<>();
    int[] row = p;
    while (row.length != 0) {
      for (final int value : row) {
        if (!seen.add(value)) {
          return false;
        }
      }
      final int[] next = new int[row.length - 1];
      for (int k = 0; k < next.length; ++k) {
        next[k] = row[k] - row[k + 1];
      }
      row = next;
    }
    return true;
  }
}
