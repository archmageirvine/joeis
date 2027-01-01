package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticSequence;

/**
 * A316211 Number of strict integer partitions of n into Fermi-Dirac primes.
 * @author Gregory Morse
 */
public class A316211 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A316211() {
    super(0, true, k -> Functions.OMEGA.i(k) == 1 && Integer.bitCount(Functions.BIG_OMEGA.i(k)) == 1);
  }
}
