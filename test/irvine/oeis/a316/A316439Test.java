package irvine.oeis.a316;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001055;
import irvine.oeis.a317.A317751;
import junit.framework.TestCase;

/**
 * Tests for length totals and possible factorization GCDs.
 * @author Gregory Morse
 */
public class A316439Test extends TestCase {

  public void testRowSums() {
    final A316439 seq = new A316439();
    final A001055 total = new A001055();
    for (int n = 2; n <= 200; ++n) {
      Z sum = Z.ZERO;
      for (int k = Functions.BIG_OMEGA.i(n); k > 0; --k) {
        sum = sum.add(seq.next());
      }
      assertEquals(total.a(n), sum);
    }
  }

  private void gcds(final int n, final int gcd, final Set<Integer> result) {
    if (n == 1) {
      if (gcd != 0) {
        result.add(gcd);
      }
    } else {
      for (int d = 2; d <= n; ++d) {
        if (n % d == 0) {
          gcds(n / d, Functions.GCD.i(gcd, d), result);
        }
      }
    }
  }

  public void testGcdCounts() {
    final A317751 seq = new A317751();
    for (int n = 1; n <= 100; ++n) {
      final Set<Integer> result = new HashSet<>();
      gcds(n, 0, result);
      assertEquals(Z.valueOf(result.size()), seq.next());
    }
  }
}
