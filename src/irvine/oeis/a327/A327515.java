package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327515 Number of steps to reach a fixed point starting with n and repeatedly taking the quotient by the maximum divisor that is 1, 2, or a nonprime number whose prime indices are pairwise coprime (A327512, A327514).
 * @author Gregory Morse
 */
public class A327515 extends LambdaSequence {

  /** Construct the sequence. */
  public A327515() {
    super(1, n -> PrimeIndexDivisors.steps(Z.valueOf(n), Rule.PAIRWISE_OR_TWO));
  }
}
