package irvine.oeis.a333;

import irvine.oeis.PartitionRunStatistics;

/**
 * A333190 Number of integer partitions of n whose run-lengths are either strictly increasing or strictly decreasing.
 * @author Gregory Morse
 */
public class A333190 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A333190() {
    super(0, true, p -> monotone(p, true));
  }
}
