package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327538 Number of steps to reach a fixed point starting with n and repeatedly taking the quotient by the maximum divisor that is 1, prime, or whose prime indices are relatively prime (A327535, A327537).
 * @author Gregory Morse
 */
public class A327538 extends LambdaSequence {

  /** Construct the sequence. */
  public A327538() {
    super(1, n -> PrimeIndexDivisors.steps(Z.valueOf(n), Rule.PRIME_OR_RELATIVELY_PRIME));
  }
}
