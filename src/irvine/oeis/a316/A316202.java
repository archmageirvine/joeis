package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.PartitionStatisticSequence;

/**
 * A316202 Number of integer partitions of n into Fermi-Dirac primes.
 * @author Gregory Morse
 */
public class A316202 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A316202() {
    super(0, false, k -> Predicates.PRIME_POWER.is(k) && Integer.bitCount(Functions.BIG_OMEGA.i(k)) == 1);
  }
}
