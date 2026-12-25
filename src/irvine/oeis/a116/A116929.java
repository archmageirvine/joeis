package irvine.oeis.a116;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116929 Triangle read by rows: T(n,k) is the number of partitions of n into odd parts such that the sum of the parts, counted without multiplicities, is equal to k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116929 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116929() {
    super(1, 1, 1, 2, 1, 0, n -> n, false, (p, m) -> p);
  }
}
