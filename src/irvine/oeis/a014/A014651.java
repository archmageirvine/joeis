package irvine.oeis.a014;

import irvine.math.function.Functions;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A014651 Number of partitions of n into its nonprime divisors with at least one part of size 1.
 * @author Sean A. Irvine
 */
public class A014651 extends DivisorPartitions {

  /** Construct the sequence. */
  public A014651() {
    super(k -> Functions.BIG_OMEGA.i(k) > 1);
  }
}
