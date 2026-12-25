package irvine.oeis.a353;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A353867 Heinz numbers of integer partitions where every partial run (consecutive constant subsequence) has a different sum, and these sums include every integer from 0 to the greatest part.
 * @author Gregory Morse
 */
public class A353867 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A353867() {
    super(true, A353867::accept);
  }

  private static boolean accept(final int[] p) {
    final Set<Long> sums = new HashSet<>();
    long max = 0;
    long sum = 0;
    for (int k = 0; k < p.length; ++k) {
      sum = k != 0 && p[k] == p[k - 1] ? sum + p[k] : p[k];
      if (!sums.add(sum)) {
        return false;
      }
      max = Math.max(max, sum);
    }
    return sums.size() == max;
  }
}
