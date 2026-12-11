package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327391 Number of divisors of n that are 1, prime, or whose prime indices are pairwise coprime.
 * @author Gregory Morse
 */
public class A327391 extends LambdaSequence {

  /** Construct the sequence. */
  public A327391() {
    super(1, n -> PrimeIndexDivisors.count(Z.valueOf(n), Rule.PAIRWISE, true));
  }
}
