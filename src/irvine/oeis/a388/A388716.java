package irvine.oeis.a388;

import irvine.oeis.PartitionRunStatistics;

/**
 * A388716 Number of integer partitions of n with strictly superdiagonal run-lengths.
 * @author Gregory Morse
 */
public class A388716 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A388716() {
    super(0, true, p -> {
      final int[] r = runs(p);
      for (int k = 0; k < r.length; ++k) {
        if (r[k] <= k + 1) {
          return false;
        }
      }
      return true;
    });
  }
}
