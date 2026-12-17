package irvine.oeis.a357;

import irvine.oeis.PeriodicPartitionSums;

/**
 * A357637 Triangle read by rows where T(n,k) is the number of integer partitions of n with half-alternating sum k, where k ranges from -n to n in steps of 2.
 * @author Gregory Morse
 */
public class A357637 extends PeriodicPartitionSums {

  /** Construct the sequence. */
  public A357637() {
    super(false, false);
  }
}
