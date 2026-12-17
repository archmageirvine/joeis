package irvine.oeis.a385;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A385814 Triangle read by rows where T(n,k) is the number of integer partitions of n with k maximal proper anti-runs (sequences decreasing by more than 1).
 * @author Gregory Morse
 */
public class A385814 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A385814() {
    super(0, false, (n, p) -> {
      int runs = 1;
      for (int k = 1; k < p.length; ++k) {
        if (p[k - 1] - p[k] <= 1) {
          ++runs;
        }
      }
      return runs;
    });
  }
}
