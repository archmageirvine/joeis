package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a265.A265388;
import irvine.oeis.a395.A395746;

import junit.framework.TestCase;

/**
 * Check even-binomial gcds by direct gcds and by unfused base-p expansion.
 * @author Gregory Morse
 */
public class EvenBinomialGcdTest extends TestCase {

  public void testDirectBinomialGcds() {
    final Sequence seq = new A265388();
    for (long n = 1; n <= 120; ++n) {
      Z gcd = Z.ZERO;
      for (long k = 1; k < n; ++k) {
        gcd = gcd.gcd(Binomial.binomial(2 * n, 2 * k));
      }
      assertEquals("n = " + n, gcd, seq.next());
    }
  }

  private Z byPrimeFactors(final long n) {
    Z result = Long.bitCount(n) == 1 ? Z.TWO : Z.ONE;
    for (final Z q : Jaguar.factor(n * (2 * n - 1)).toZArray()) {
      final long p = q.longValueExact();
      if (p > 2) {
        long sum = 0;
        for (long m = 2 * n; m > 0 && sum <= 2; m /= p) {
          sum += m % p;
        }
        if (sum == 2) {
          result = result.multiply(p);
        }
      }
    }
    return result;
  }

  public void testBlockBoundaries() {
    final Sequence seq = new A265388();
    for (long n = 1; n <= 65540; ++n) {
      final Z value = seq.next();
      final long residue = n % 16384;
      if (n > 1 && (residue <= 4 || residue >= 16380 || n % 701 == 0)) {
        assertEquals("n = " + n, byPrimeFactors(n), value);
      }
    }
  }

  public void testRadicalFilter() {
    final Sequence root = new A265388();
    final Sequence filtered = new A395746();
    for (long n = 1; n <= 2000; ++n) {
      if (root.next().equals(Functions.RAD.z(n * (2 * n - 1)))) {
        assertEquals(Z.valueOf(n), filtered.next());
      }
    }
  }
}
