package irvine.math.group;

import junit.framework.TestCase;

/**
 * Tests additive representations by literal repeated multiplication modulo each prime.
 * @author Gregory Morse
 */
public class PrimeRootSumsTest extends TestCase {

  private static boolean prime(final int n) {
    if (n < 2) {
      return false;
    }
    for (int d = 2; d * d <= n; ++d) {
      if (n % d == 0) {
        return false;
      }
    }
    return true;
  }

  private static int order(final int r, final int p) {
    int a = r;
    int count = 1;
    while (a != 1) {
      a = a * r % p;
      ++count;
    }
    return count;
  }

  private void check(final boolean primeRoot) {
    final PrimeRootSums sums = new PrimeRootSums(primeRoot);
    for (int n = 1; n <= 120; ++n) {
      int count = 0;
      int least = 0;
      for (int p = n / 2 + 1; p < n; ++p) {
        final int r = n - p;
        if (prime(p) && (!primeRoot || prime(r)) && order(r, p) == p - 1) {
          if (least == 0) {
            least = p;
          }
          ++count;
        }
      }
      assertEquals(least, sums.least(n));
      assertEquals(count, sums.count(n));
    }
  }

  public void testAnyRoot() {
    check(false);
  }

  public void testPrimeRoot() {
    check(true);
    assertEquals(0, new PrimeRootSums(true).least(62L * 62 * 62));
  }
}
