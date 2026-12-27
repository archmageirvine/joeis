package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A095419 Indices of the primes in A095649: A095649(n) = prime(a(n)).
 * @author Gregory Morse
 */
public class A095419 extends A095649 {

  @Override
  public Z next() {
    return Functions.PRIME_PI.z(super.next());
  }
}
