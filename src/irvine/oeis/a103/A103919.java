package irvine.oeis.a103;

import irvine.oeis.triangle.PartitionStatisticTriangle;

/**
 * A103919 Triangle of numbers of partitions of n with total number of odd parts equal to k from {0,...,n}.
 * @author Gregory Morse
 */
public class A103919 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A103919() {
    super(0, 0, 0, 1, 1, 0, n -> n, false, (k, j) -> (k & 1) == 1 ? j : 0);
  }
}
