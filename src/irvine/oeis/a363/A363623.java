package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticRows;

/**
 * A363623 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with reverse-weighted alternating sum k (leading and trailing 0's omitted).
 * @author Gregory Morse
 */
public class A363623 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A363623() {
    super(0, 0, false, p -> weighted(p, true));
  }
}
