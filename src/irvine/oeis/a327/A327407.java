package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327407 Number of steps to reach a fixed point starting with n and repeatedly taking the quotient over the maximum divisor that is 1, prime, or whose prime indices are pairwise coprime. (A327389, A327401).
 * @author Gregory Morse
 */
public class A327407 extends LambdaSequence {

  /** Construct the sequence. */
  public A327407() {
    super(1, n -> PrimeIndexDivisors.steps(Z.valueOf(n), Rule.PAIRWISE));
  }
}
