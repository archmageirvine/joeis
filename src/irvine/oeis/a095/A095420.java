package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A095420 Indices of the primes in A095651: A095651(n) = prime(a(n)).
 * @author Gregory Morse
 */
public class A095420 extends A095651 {

  @Override
  public Z next() {
    return Functions.PRIME_PI.z(super.next());
  }
}
