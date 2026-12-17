package irvine.oeis.a357;

import irvine.oeis.PeriodicPartitionSums;

/**
 * A357704 Triangle read by rows where T(n,k) is the number of reversed integer partitions of n with half-alternating sum k, where k ranges from -n to n in steps of 2.
 * @author Gregory Morse
 */
public class A357704 extends PeriodicPartitionSums {

  /** Construct the sequence. */
  public A357704() {
    super(false, true);
  }
}
