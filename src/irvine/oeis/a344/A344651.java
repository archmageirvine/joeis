package irvine.oeis.a344;

import irvine.oeis.PartitionStatisticRows;

/**
 * A344651 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with alternating sum k, with k ranging from n mod 2 to n in steps of 2.
 * @author Gregory Morse
 */
public class A344651 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A344651() {
    super(0, 0, true, PartitionStatisticRows::alternating);
  }
}
