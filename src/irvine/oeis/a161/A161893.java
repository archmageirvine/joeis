package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161893 Denominators of S(n) = Sum_{j=2..n} (pi((j+1)^2) - pi(j^2))/(pi((j+1)^2)*pi(j^2)) where pi(k) = A000720(k).
 * @author Gregory Morse
 */
public class A161893 extends LambdaSequence {

  /** Construct the sequence. */
  public A161893() {
    super(2, n ->
      Rationals.SINGLETON.sum(2, n, k -> new Q(Functions.PRIME_PI.z(Z.valueOf(k).add(1).square())
        .subtract(Functions.PRIME_PI.z(Z.valueOf(k).square())), Functions.PRIME_PI.z(Z.valueOf(k).add(1)
        .square()).multiply(Functions.PRIME_PI.z(Z.valueOf(k).square())))).den());
  }
}
