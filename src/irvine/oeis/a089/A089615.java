package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089615 Number of primes between n^2 and (n+1/5)^2.
 * @author Gregory Morse
 */
public class A089615 extends LambdaSequence {

  /** Construct the sequence. */
  public A089615() {
    super(1, n -> Functions.PRIME_PI.z(new Q(Z.valueOf(n).multiply(5).add(1), 5).square().floor())
      .subtract(Functions.PRIME_PI.z(Z.valueOf(n).square())));
  }
}
