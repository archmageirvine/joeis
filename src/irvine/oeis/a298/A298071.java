package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A298071 Number of primes between floor(3*n/2) and 2*n (inclusive).
 * @author Gregory Morse
 */
public class A298071 extends LambdaSequence {

  /** Construct the sequence. */
  public A298071() {
    super(1, n ->
      Functions.PRIME_PI.z(Z.TWO.multiply(n)).subtract(Functions.PRIME_PI.z(new Q(Z.THREE.multiply(n),
        2).floor())).add(new Q(Z.THREE.multiply(n), 2).floor().isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
