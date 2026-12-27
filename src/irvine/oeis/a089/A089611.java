package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089611 Number of primes between n^2 and (n+1/3)^2.
 * @author Gregory Morse
 */
public class A089611 extends LambdaSequence {

  /** Construct the sequence. */
  public A089611() {
    super(1, n -> Functions.PRIME_PI.z(new Q(Z.valueOf(n).multiply(3).add(1), 3).square().floor())
      .subtract(Functions.PRIME_PI.z(Z.valueOf(n).square())));
  }
}
