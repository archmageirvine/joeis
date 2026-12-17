package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A363946 Triangle read by rows where T(n,k) is the number of integer partitions of n with high mean k.
 * @author Gregory Morse
 */
public class A363946 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A363946() {
    super(0, false, (n, p) -> (n - 1) / p.length + 1);
  }
}
