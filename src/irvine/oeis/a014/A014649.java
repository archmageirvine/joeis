package irvine.oeis.a014;

import irvine.math.function.Functions;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A014649 Number of partitions of n into its nonprime power divisors with at least one part of size 1.
 * @author Sean A. Irvine
 */
public class A014649 extends DivisorPartitions {

  /** Construct the sequence. */
  public A014649() {
    super(k -> Functions.OMEGA.i(k) > 1);
  }
}
