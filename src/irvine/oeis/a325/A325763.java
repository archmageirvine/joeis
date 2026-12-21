package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325763 Heinz numbers of integer partitions whose consecutive subsequence-sums cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325763 extends HeinzPartitionSequence {

  static long sums(final int[] p, final boolean unique, final boolean byPosition) {
    final Set<Long> sums = new HashSet<>();
    for (int i = 0; i < p.length; ++i) {
      long s = 0;
      for (int j = i; j < p.length; ++j) {
        s += p[j];
        // A constant block may recur inside a longer run.
        if (!sums.add(s) && unique && (byPosition || i == 0 || p[i - 1] != p[j])) {
          return -1;
        }
      }
    }
    return sums.size();
  }

  /** Construct the sequence. */
  public A325763() {
    super(true, p -> sums(p, false, false) == sum(p));
  }
}
