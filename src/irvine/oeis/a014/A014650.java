package irvine.oeis.a014;

import irvine.math.function.Functions;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A014650 Number of partitions of n into its divisors that are powers of primes (A000961) with at least one part of size 1.
 * @author Sean A. Irvine
 */
public class A014650 extends DivisorPartitions {

  /** Construct the sequence. */
  public A014650() {
    super(k -> Functions.OMEGA.i(k) == 1);
  }
}
