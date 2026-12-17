package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A363945 Triangle read by rows where T(n,k) is the number of integer partitions of n with low mean k.
 * @author Gregory Morse
 */
public class A363945 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A363945() {
    super(0, false, (n, p) -> n / p.length);
  }
}
