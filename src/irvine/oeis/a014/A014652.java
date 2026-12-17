package irvine.oeis.a014;

import irvine.math.function.Functions;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A014652 Number of partitions of n in its prime divisors with at least one part of size 1.
 * @author Sean A. Irvine
 */
public class A014652 extends DivisorPartitions {

  /** Construct the sequence. */
  public A014652() {
    super(k -> Functions.BIG_OMEGA.i(k) == 1);
  }
}
