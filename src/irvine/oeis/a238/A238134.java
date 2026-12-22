package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238134 Number of primes p &lt; n with q = floor((n-p)/4) and prime(q) - q + 1 both prime.
 * @author Gregory Morse
 */
public class A238134 extends LambdaSequence {

  /** Construct the sequence. */
  public A238134() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> (new Q(Z.valueOf(n).subtract(Functions.PRIME.z(k)),
        4).floor().isProbablePrime() && Functions.PRIME.z(new Q(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)), 4).floor()).subtract(new Q(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)), 4).floor()).add(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
