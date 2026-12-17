package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A360675 Triangle read by rows where T(n,k) is the number of integer partitions of n whose right half (exclusive) sums to k, where k ranges from 0 to n.
 * @author Gregory Morse
 */
public class A360675 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A360675() {
    super(0, false, (n, p) -> {
      int sum = 0;
      for (int k = 0; k < p.length / 2; ++k) {
        sum += p[p.length - 1 - k];
      }
      return sum;
    });
  }
}
