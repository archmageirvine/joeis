package irvine.oeis.a364;

import irvine.oeis.PartitionStatisticTriangle;

/**
 * A364060 Triangle read by rows where T(n,k) is the number of integer partitions of n with rounded mean k.
 * @author Gregory Morse
 */
public class A364060 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A364060() {
    super(0, false, (n, p) -> (int) Math.rint((double) n / p.length));
  }
}
