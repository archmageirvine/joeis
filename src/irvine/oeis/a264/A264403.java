package irvine.oeis.a264;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A264403 Triangle read by rows: T(n,k) is the number of partitions of n in which the sum of the parts of multiplicity 1 is equal to k (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A264403 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A264403() {
    super(0, 0, 0, 1, 1, 0, n -> n, false, (p, m) -> m == 1 ? p : 0);
  }
}
