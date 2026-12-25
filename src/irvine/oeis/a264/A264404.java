package irvine.oeis.a264;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A264404 Triangle read by rows: T(n,k) is the number of partitions of n in which the sum of the parts of multiplicity greater than 1 is k (0&lt;=k). For example, in the partition [3,2,2,1,1,1] the sum k is 2 + 1 = 3.
 * @author Gregory Morse
 */
public class A264404 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A264404() {
    super(0, 0, 0, 1, 1, 0, n -> n / 2, true, (p, m) -> m >= 2 ? p : 0);
  }
}
