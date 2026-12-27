package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A095650 Indices of the primes in A095673: A095673(n) = prime(a(n)).
 * @author Gregory Morse
 */
public class A095650 extends A095673 {

  @Override
  public Z next() {
    return Functions.PRIME_PI.z(super.next());
  }
}
