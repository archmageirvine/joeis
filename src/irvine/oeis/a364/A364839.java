package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364839 Number of strict integer partitions of n such that some part can be written as a nonnegative linear combination of the others.
 * @author Gregory Morse
 */
public class A364839 extends LambdaSequence {

  // Process parts in increasing order; only smaller parts can contribute.
  static boolean redundant(final int[] p, final boolean ignoreDuplicates) {
    final boolean[] seen = new boolean[p[0] + 1];
    seen[0] = true;
    for (int k = p.length - 1; k >= 0; --k) {
      final int v = p[k];
      if (ignoreDuplicates && k + 1 < p.length && v == p[k + 1]) {
        continue;
      }
      if (seen[v]) {
        return true;
      }
      for (int i = v; i < seen.length; ++i) {
        seen[i] |= seen[i - v];
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A364839() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), p -> redundant(p, false)));
  }
}
