package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229989 Number of primes in the interval [floor(n/2), floor(3n/2)].
 * @author Gregory Morse
 */
public class A229989 extends LambdaSequence {

  /** Construct the sequence. */
  public A229989() {
    super(1, n ->
      Functions.PRIME_PI.z(new Q(Z.THREE.multiply(n), 2).floor()).subtract(Functions.PRIME_PI.z(new Q(n,
        2).floor().subtract(1))));
  }
}
