package irvine.oeis.a116;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116633 Triangle read by rows: T(n,k) is the number of partitions of n having exactly k parts that are multiple of 3 (n&gt;=0, 0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A116633 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116633() {
    super(0, 0, 0, 1, 1, 0, n -> n / 3, false, (k, j) -> k % 3 == 0 ? j : 0);
  }
}
