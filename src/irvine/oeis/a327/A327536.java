package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327536 Number of divisors of n that are 1, prime, or whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A327536 extends LambdaSequence {

  /** Construct the sequence. */
  public A327536() {
    super(1, n -> PrimeIndexDivisors.count(Z.valueOf(n), Rule.PRIME_OR_RELATIVELY_PRIME, true));
  }
}
