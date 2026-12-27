package irvine.oeis.a382;

import irvine.oeis.partition.UniqueSetPartition;

/**
 * A382460 Number of integer partitions of n that can be partitioned into sets with distinct sums in exactly one way.
 * @author Gregory Morse
 */
public class A382460 extends UniqueSetPartition {

  /** Construct the sequence. */
  public A382460() {
    super(false, true);
  }
}
