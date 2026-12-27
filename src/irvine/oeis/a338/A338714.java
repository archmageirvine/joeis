package irvine.oeis.a338;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338714 Number of numbers of the form i*n with 1 &lt;= i &lt;= n and tau(i*n) = 6.
 * @author Gregory Morse
 */
public class A338714 extends LambdaSequence {

  /** Construct the sequence. */
  public A338714() {
    super(1, A338714::count);
  }

  private static Z count(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    // Exactly six divisors means a fifth power or p^2*q with p != q.
    if (primes.length == 1) {
      final int exponent = fs.getExponent(primes[0]);
      if (exponent == 1) {
        return Functions.PRIME_PI.z(Functions.SQRT.l(n));
      }
      if (exponent == 2) {
        return Functions.PRIME_PI.z(n).subtract(1);
      }
      return exponent >= 3 && exponent <= 5 ? Z.ONE : Z.ZERO;
    }
    if (primes.length == 2) {
      final int e = fs.getExponent(primes[0]);
      final int f = fs.getExponent(primes[1]);
      return Z.valueOf((e <= 2 && f == 1 ? 1 : 0) + (e == 1 && f <= 2 ? 1 : 0));
    }
    return Z.ZERO;
  }
}
