package irvine.oeis.a365;

import irvine.oeis.PartitionSumRows;

/**
 * A365383 Triangle read by rows where T(n,k) is the number of integer partitions of n that can be linearly combined with nonnegative coefficients to obtain k.
 * @author Gregory Morse
 */
public class A365383 extends PartitionSumRows {

  /** Construct the sequence. */
  public A365383() {
    super(0, 0, false, true, PartitionSumRows::unbounded);
  }
}
