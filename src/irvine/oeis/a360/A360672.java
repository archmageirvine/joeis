package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A360672 Triangle read by rows where T(n,k) is the number of integer partitions of n whose left half (exclusive) sums to k, where k ranges from 0 to n.
 * @author Gregory Morse
 */
public class A360672 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A360672() {
    super(0, false, (n, p) -> {
      int sum = 0;
      for (int k = 0; k < p.length / 2; ++k) {
        sum += p[k];
      }
      return sum;
    });
  }
}
