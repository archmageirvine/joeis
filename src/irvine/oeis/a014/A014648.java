package irvine.oeis.a014;

import irvine.oeis.partition.DivisorPartitions;

/**
 * A014648 Number of partitions of n into its divisors with at least one part of size 1.
 * @author Sean A. Irvine
 */
public class A014648 extends DivisorPartitions {

  /** Construct the sequence. */
  public A014648() {
    super(k -> true);
  }
}
