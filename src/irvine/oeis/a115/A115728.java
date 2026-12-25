package irvine.oeis.a115;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A115728 Number of subpartitions of the integer partitions, with parts written in nonincreasing order and the partitions of each weight listed in decreasing lexicographic order.
 * @author Gregory Morse
 */
public class A115728 extends OrderedPartitionProfile {

  private static Z subpartitions(final int[] p) {
    if (p.length == 0) {
      return Z.ONE;
    }
    final Z[] counts = new Z[p[0] + 1];
    Arrays.fill(counts, Z.ONE);
    // At bound j choose the first remaining part in 0..min(j, p[k]).
    for (int k = p.length - 1; k >= 0; --k) {
      Z total = Z.ZERO;
      for (int j = 0; j < counts.length; ++j) {
        if (j <= p[k]) {
          total = total.add(counts[j]);
        }
        counts[j] = total;
      }
    }
    return counts[p[0]];
  }

  /** Construct the sequence. */
  public A115728() {
    super(0, (p, q) -> Arrays.compare(q, p), false, A115728::subpartitions);
  }
}
