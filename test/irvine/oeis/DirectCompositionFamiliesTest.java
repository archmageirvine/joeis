package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a001.A001597;
import irvine.oeis.a025.A025487;
import irvine.oeis.a174.A174524;
import irvine.oeis.a175.A175064;
import irvine.oeis.a232.A232094;
import irvine.oeis.a298.A298640;
import irvine.oeis.a342.A342929;
import junit.framework.TestCase;

/**
 * Test direct arithmetic and recurrence implementations of OEIS compositions.
 * @author Gregory Morse
 */
public class DirectCompositionFamiliesTest extends TestCase {

  private static long totalFactors(final long n, final long minimum, final int length) {
    if (n == 1) {
      return length;
    }
    long result = n >= minimum ? length + 1 : 0;
    for (long d = minimum; d <= n / d; ++d) {
      if (n % d == 0) {
        result += totalFactors(n / d, d, length + 1);
      }
    }
    return result;
  }

  public void testUnorderedFactorizations() {
    final Sequence signature = new A025487();
    final Sequence sequence = new A174524();
    for (int k = 0; k < 125; ++k) {
      assertEquals(Z.valueOf(totalFactors(signature.next().longValueExact(), 2, 0)), sequence.next());
    }
  }

  public void testRepeatedDivisors() {
    final Sequence signature = new A025487();
    final Sequence sequence = new A342929();
    for (int k = 0; k < 100; ++k) {
      final long n = signature.next().longValueExact();
      int count = 1;
      for (long d = 2; d <= n; ++d) {
        long rem = n;
        while (rem % d == 0) {
          ++count;
          rem /= d;
        }
      }
      assertEquals(Z.valueOf(count), sequence.next());
    }
  }

  public void testFactorialDigitsBeyondDecimal() {
    final Sequence sequence = new A232094();
    Z observed = Z.ZERO;
    for (int n = 0; n <= 8519; ++n) {
      observed = sequence.next();
    }
    long value = 8519L * 8520 / 2;
    int count = 0;
    for (int base = 2; value != 0; ++base) {
      if (value % base != 0) {
        ++count;
      }
      value /= base;
    }
    assertEquals(Z.valueOf(count), observed);
  }

  public void testPerfectPowerRepresentations() {
    final Sequence sequence = new A175064();
    final Sequence powers = new A001597();
    for (int k = 0; k < 30; ++k) {
      final long n = powers.next().longValueExact();
      int count = 1;
      for (long base = 2; base <= n / base; ++base) {
        long power = base * base;
        while (power < n && power <= n / base) {
          power *= base;
        }
        if (power == n) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), sequence.next());
    }
  }

  private static long literalCompositions(final int total) {
    if (total == 0) {
      return 1;
    }
    long count = 0;
    for (int p = 2; p * p <= total; ++p) {
      count += literalCompositions(total - p * p);
    }
    return count;
  }

  public void testSquareCompositions() {
    final Sequence sequence = new A298640();
    for (int n = 0; n <= 6; ++n) {
      assertEquals(Z.valueOf(literalCompositions(n * n)), sequence.next());
    }
  }
}
