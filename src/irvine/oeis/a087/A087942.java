package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticSequence;

/**
 * A087942 Number of partitions of n into as many primes as n has prime factors.
 * @author Gregory Morse
 */
public class A087942 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A087942() {
    super(1, false, p -> Z.valueOf(p).isProbablePrime(),
      (p, m) -> m,
      n -> Functions.BIG_OMEGA.i(n));
  }
}
