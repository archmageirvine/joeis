package irvine.oeis.a116;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116861 Triangle read by rows: T(n,k) is the number of partitions of n such that the sum of the parts, counted without multiplicities, is equal to k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A116861 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116861() {
    super(1, 1, 1, 1, 1, 0, n -> n, false, (p, m) -> p);
  }
}
