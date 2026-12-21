package irvine.oeis.a316;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A316313 Number of integer partitions of n such that every distinct submultiset has a different average.
 * @author Gregory Morse
 */
public class A316313 extends LambdaSequence {

  private static boolean search(final int[] p, final int start, final long sum, final int size, final Set<Q> seen) {
    for (int j = start; j < p.length; ++j) {
      final long next = sum + p[j];
      if (!seen.add(new Q(next, size + 1)) || !search(p, j + 1, next, size + 1, seen)) {
        return false;
      }
    }
    return true;
  }

  static boolean distinctAverages(final int[] p) {
    return search(p, 0, 0, 0, new HashSet<>());
  }

  /** Construct the sequence. */
  public A316313() {
    // Repeated parts give the same average for one and two copies.
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), A316313::distinctAverages));
  }
}
