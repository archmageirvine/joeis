package irvine.oeis.a385;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A385815 Triangle read by rows where T(n,k) is the number of integer partitions of n with k maximal runs of consecutive elements decreasing by 0 or 1.
 * @author Gregory Morse
 */
public class A385815 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A385815() {
    super(0, false, (n, p) -> {
      int runs = 1;
      for (int k = 1; k < p.length; ++k) {
        if (p[k - 1] - p[k] > 1) {
          ++runs;
        }
      }
      return runs;
    });
  }
}
