package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A351541 Even numbers k that have an odd prime factor p such that p^(1+valuation(k,p)) divides sigma(k), but p does not divide A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A351541 extends FilterSequence {

  private static final Fast PRIMES = new Fast();

  private static boolean matches(final Z n, final boolean exceed) {
    final Z sigma = Functions.SIGMA1.z(n);
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      if (p.isOdd()) {
        final int e = Functions.VALUATION.i(sigma, p);
        final int original = fs.getExponent(p);
        if ((exceed ? e > original : e > 0 && e != original) && !n.mod(PRIMES.prevPrime(p)).isZero()) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Select even numbers by shared prime exponents and the shifted support.
   * @param exceed whether the new exponent must strictly exceed the old one
   */
  protected A351541(final boolean exceed) {
    super(1, new A005843().skip(), n -> matches(n, exceed));
  }

  /** Construct the sequence. */
  public A351541() {
    this(true);
  }
}
