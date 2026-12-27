package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A095648 Indices of the primes in A095672: A095672(n) = prime(a(n)).
 * @author Gregory Morse
 */
public class A095648 extends A095672 {

  @Override
  public Z next() {
    return Functions.PRIME_PI.z(super.next());
  }
}
