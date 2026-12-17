package irvine.oeis.a325;

import irvine.oeis.PartitionComparisons;

/**
 * A325393 Number of integer partitions of n whose k-th differences are strictly decreasing for all k &gt;= 0.
 * @author Gregory Morse
 */
public class A325393 extends PartitionComparisons {

  /** Construct the sequence. */
  public A325393() {
    super(false, true);
  }
}
