package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238890 a(n) = |{0 &lt; k &lt;= n: prime(k*n) - pi(k*n) is prime}|, where pi(x) denotes the number of primes not exceeding x.
 * @author Gregory Morse
 */
public class A238890 extends LambdaSequence {

  /** Construct the sequence. */
  public A238890() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Functions.PRIME.z(Z.valueOf(k).multiply(n))
        .subtract(Functions.PRIME_PI.z(Z.valueOf(k).multiply(n))).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
