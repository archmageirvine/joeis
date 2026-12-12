package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check finite differences against direct chain enumeration.
 * @author Gregory Morse
 */
public class FactorExponentChainsTest extends TestCase {

  public void testDivisorRecursion() {
    final Z[] expected = new Z[81];
    expected[1] = Z.ONE;
    for (int n = 2; n < expected.length; ++n) {
      Z term = Z.ZERO;
      for (int k = 1; k < n; ++k) {
        if (n % k == 0) {
          term = term.add(expected[k]);
        }
      }
      expected[n] = term;
      final FactorSequence factorization = Jaguar.factor(n);
      final Z[] primes = factorization.toZArray();
      final int[] exponents = new int[primes.length];
      for (int k = 0; k < primes.length; ++k) {
        exponents[k] = factorization.getExponent(primes[k]);
      }
      assertEquals(term, FactorExponentChains.count(exponents));
    }
    final Sequence factorial = new FactorExponentChains(true, false);
    for (final int n : new int[] {1, 1, 2, 6, 40, 264}) {
      assertEquals(Z.valueOf(n), factorial.next());
    }
  }
}
