package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.ArithmeticDerivativeBlock;
import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a000.A000040;
import irvine.oeis.a327.A327936;
import irvine.oeis.a358.A358235;
import irvine.oeis.transform.PrimitiveDivisibilitySequence;
import junit.framework.TestCase;

/**
 * Differential tests of primorial comparison, carry, and rounding operations.
 * @author Gregory Morse
 */
public class PrimorialDigitComparisonsTest extends TestCase {

  public void testDigitArithmetic() {
    final DirectSequence carries = new A327936();
    for (long a = 0; a < 55; ++a) {
      for (long b = 0; b < 55; ++b) {
        final Z x = Functions.PRIMORIAL_BASE_EXP.z(a);
        final Z y = Functions.PRIMORIAL_BASE_EXP.z(b);
        final Z carry = carries.a(x.multiply(y));
        assertEquals(x.mod(y).isZero(), PrimorialDigitArithmetic.divides(Z.valueOf(a), Z.valueOf(b)));
        assertEquals(carry, PrimorialDigitArithmetic.carryProduct(Z.valueOf(a), Z.valueOf(b)));
        assertEquals(carry.isOne(), PrimorialDigitArithmetic.carryFree(Z.valueOf(a), Z.valueOf(b)));
      }
    }
  }

  public void testEncodedBounds() {
    for (long n = 0; n < 100; ++n) {
      final Z value = Z.valueOf(n);
      final Z encoded = Functions.PRIMORIAL_BASE_EXP.z(n);
      assertTrue(PrimorialDigitArithmetic.encodedAtMost(value, encoded));
      assertFalse(PrimorialDigitArithmetic.encodedAtMost(value, encoded.subtract(1)));
      if (n > 0) {
        final Z log = Functions.PRIMORIAL_BASE_LOG.z(n);
        assertTrue(PrimorialDigitArithmetic.logAtMost(Jaguar.factor(n), log));
        assertFalse(PrimorialDigitArithmetic.logAtMost(Jaguar.factor(n), log.subtract(1)));
      }
    }
  }

  public void testNearestCoprime() {
    for (long n = 0; n < 180; ++n) {
      final Z derivative = Functions.ARD.z(n);
      long below = n;
      while (!Functions.PRIMORIAL_BASE_EXP.z(below).gcd(derivative).isOne()) {
        --below;
      }
      assertEquals(Z.valueOf(n - below), PrimorialDigitArithmetic.coprimeDistance(Z.valueOf(n), false));
      if (n > 1) {
        long above = n;
        while (!Functions.PRIMORIAL_BASE_EXP.z(above).gcd(derivative).isOne()) {
          ++above;
        }
        assertEquals(Z.valueOf(above - n), PrimorialDigitArithmetic.coprimeDistance(Z.valueOf(n), true));
      }
    }
  }

  public void testCarryFreeFactorizations() {
    final DirectSequence carries = new A327936();
    for (long n = 1; n <= 120; ++n) {
      long count = 0;
      for (long x = 1; x <= n / x; ++x) {
        if (n % x == 0) {
          final long y = n / x;
          final Z u = Functions.PRIMORIAL_BASE_EXP.z(Functions.ARD.z(x).multiply(y));
          final Z v = Functions.PRIMORIAL_BASE_EXP.z(Functions.ARD.z(y).multiply(x));
          if (carries.a(u.multiply(v)).isOne()) {
            ++count;
          }
        }
      }
      assertEquals(count, A358235.count(Z.valueOf(n)));
    }
  }

  public void testPrimitiveSubsequence() {
    final Sequence primitive = new PrimitiveDivisibilitySequence(1, new A000027().skip(1)) { };
    final Sequence primes = new A000040();
    for (int k = 0; k < 100; ++k) {
      assertEquals(primes.next(), primitive.next());
    }
  }

  public void testArithmeticDerivativeBlock() {
    final ArithmeticDerivativeBlock block = new ArithmeticDerivativeBlock(100);
    for (final long start : new long[] {1, 2001, 65500}) {
      block.sieve(start);
      for (int k = 0; k < 100; ++k) {
        assertEquals(Functions.ARD.z(start + k), block.value(k));
        assertEquals(Jaguar.factor(start + k).isSquareFree(), block.isSquareFree(k));
      }
    }
  }
}
