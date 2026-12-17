package irvine.oeis.a357;

import irvine.oeis.PeriodicPartitionSums;

/**
 * A357705 Triangle read by rows where T(n,k) is the number of reversed integer partitions of n with skew-alternating sum k, where k ranges from -n to n in steps of 2.
 * @author Gregory Morse
 */
public class A357705 extends PeriodicPartitionSums {

  /** Construct the sequence. */
  public A357705() {
    super(true, true);
  }
}
