package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089617 Number of primes between n^2 and (n+1/7)^2.
 * @author Gregory Morse
 */
public class A089617 extends LambdaSequence {

  /** Construct the sequence. */
  public A089617() {
    super(1, n -> Functions.PRIME_PI.z(new Q(Z.valueOf(n).multiply(7).add(1), 7).square().floor())
      .subtract(Functions.PRIME_PI.z(Z.valueOf(n).square())));
  }
}
