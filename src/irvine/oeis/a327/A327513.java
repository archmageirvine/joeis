package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327513 Number of divisors of n that are 1, 2, or a nonprime number whose prime indices are pairwise coprime.
 * @author Gregory Morse
 */
public class A327513 extends LambdaSequence {

  /** Construct the sequence. */
  public A327513() {
    super(1, n -> PrimeIndexDivisors.count(Z.valueOf(n), Rule.PAIRWISE_OR_TWO, true));
  }
}
