package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327537 Quotient of n over the maximum divisor of n that is 1, prime, or whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A327537 extends LambdaSequence {

  /** Construct the sequence. */
  public A327537() {
    super(1, n -> Z.valueOf(n).divide(PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.PRIME_OR_RELATIVELY_PRIME)));
  }
}
