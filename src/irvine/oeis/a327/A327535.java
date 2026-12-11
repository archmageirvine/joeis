package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327535 Maximum divisor of n that is 1, prime, or whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A327535 extends LambdaSequence {

  /** Construct the sequence. */
  public A327535() {
    super(1, n -> PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.PRIME_OR_RELATIVELY_PRIME));
  }
}
