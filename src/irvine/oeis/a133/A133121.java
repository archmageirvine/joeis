package irvine.oeis.a133;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A133121 Triangle T(n,k) read by rows = number of partitions of n such that number of parts minus number of distinct parts is equal to k, k = 0..n-1.
 * @author Gregory Morse
 */
public class A133121 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A133121() {
    super(1, 1, 0, 1, 1, 1, n -> n - 1, false, (p, m) -> m - 1);
  }
}
