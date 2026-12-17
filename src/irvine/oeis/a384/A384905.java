package irvine.oeis.a384;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A384905 Triangle read by rows where T(n,k) is the number of strict integer partitions of n with k maximal anti-runs (decreasing by more than 1).
 * @author Gregory Morse
 */
public class A384905 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A384905() {
    super(0, true, (n, p) -> {
      int runs = 1;
      for (int k = 1; k < p.length; ++k) {
        if (p[k - 1] - p[k] == 1) {
          ++runs;
        }
      }
      return runs;
    });
  }
}
