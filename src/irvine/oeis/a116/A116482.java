package irvine.oeis.a116;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A116482 Triangle read by rows: T(n,k) is the number of partitions of n having k even parts (n&gt;=0, 0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A116482 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A116482() {
    super(0, 0, 0, 1, 1, 0, n -> n / 2, false, (k, j) -> k % 2 == 0 ? j : 0);
  }
}
