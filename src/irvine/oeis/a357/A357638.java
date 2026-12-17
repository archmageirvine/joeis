package irvine.oeis.a357;

import irvine.oeis.PeriodicPartitionSums;

/**
 * A357638 Triangle read by rows where T(n,k) is the number of integer partitions of n with skew-alternating sum k, where k ranges from -n to n in steps of 2.
 * @author Gregory Morse
 */
public class A357638 extends PeriodicPartitionSums {

  /** Construct the sequence. */
  public A357638() {
    super(true, false);
  }
}
