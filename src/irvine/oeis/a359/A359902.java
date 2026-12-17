package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A359902 Triangle read by rows where T(n,k) is the number of odd-length integer partitions of n with median k.
 * @author Gregory Morse
 */
public class A359902 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A359902() {
    super(1, false, (n, p) -> (p.length & 1) != 0 ? p[p.length / 2] : -1);
  }
}
