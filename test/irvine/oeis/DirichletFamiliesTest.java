package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.util.DivisorSubsetSums;
import irvine.math.z.Z;
import irvine.oeis.a103.A103977;
import irvine.oeis.a119.A119347;
import irvine.oeis.a175.A175851;
import irvine.oeis.a305.A305791;
import irvine.oeis.a305.A305805;
import irvine.oeis.a320.A320655;
import irvine.oeis.a322.A322353;
import irvine.oeis.a359.A359778;
import irvine.oeis.a359.A359785;
import irvine.oeis.a359.A359786;
import irvine.oeis.a378.A378643;
import junit.framework.TestCase;

/**
 * Independent checks of divisor-subset sums, multiplicative partitions and inverses.
 * @author Gregory Morse
 */
public class DirichletFamiliesTest extends TestCase {

  private static List<Z> terms(final Sequence seq, final int n) {
    final List<Z> terms = new ArrayList<>();
    terms.add(Z.ZERO);
    for (int k = 1; k <= n; ++k) {
      terms.add(seq.next());
    }
    return terms;
  }

  private static Z convolution(final List<Z> f, final List<Z> g, final int n) {
    Z sum = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        sum = sum.add(f.get(d).multiply(g.get(n / d)));
      }
    }
    return sum;
  }

  public void testDivisorSubsetSums() {
    final A103977 deficiency = new A103977();
    final A119347 count = new A119347();
    final int max = 96;
    final List<Z> a = new ArrayList<>();
    a.add(Z.ZERO);
    for (int n = 1; n <= max; ++n) {
      Set<Integer> sums = Set.of(0);
      int sigma = 0;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          final Set<Integer> newSums = new HashSet<>(sums);
          for (final int s : sums) {
            newSums.add(s + d);
          }
          sums = newSums;
          sigma += d;
        }
      }
      int best = sigma;
      for (final int s : sums) {
        best = Math.min(best, Math.abs(sigma - 2 * s));
      }
      final Z value = deficiency.next();
      assertEquals(Z.valueOf(best), value);
      a.add(value);
      assertEquals(Z.valueOf(sums.size() - 1), count.next());
    }
    final List<Z> b = terms(new A378643(), max);
    for (int n = 1; n <= max; ++n) {
      assertEquals(n == 1 ? Z.ONE : Z.ZERO, convolution(a, b, n));
    }
  }

  public void testSparseSubsetSums() {
    // The divisors of 6*p are the divisors of 6 and p times those divisors.
    final Z n = Z.valueOf(6_000_000_042L);
    assertEquals(Z.valueOf(168), DivisorSubsetSums.count(n));
    assertEquals(Z.ZERO, DivisorSubsetSums.deficiency(n));
  }

  private static int omega(int n) {
    int result = 0;
    for (int p = 2; p <= n; ++p) {
      while (n % p == 0) {
        n /= p;
        ++result;
      }
    }
    return result;
  }

  private static long semiprimePartitions(final int n, final int least, final boolean distinct) {
    if (n == 1) {
      return 1;
    }
    long result = 0;
    for (int d = least; d <= n; ++d) {
      if (n % d == 0 && omega(d) == 2) {
        result += semiprimePartitions(n / d, distinct ? d + 1 : d, distinct);
      }
    }
    return result;
  }

  public void testSemiprimePartitions() {
    final int max = 300;
    final List<Z> a = terms(new A320655(), max);
    final List<Z> b = terms(new A322353(), max);
    final List<Z> inverseA = terms(new A359785(), max);
    final List<Z> inverseB = terms(new A359786(), max);
    for (int n = 1; n <= max; ++n) {
      assertEquals(Z.valueOf(semiprimePartitions(n, 2, false)), a.get(n));
      assertEquals(Z.valueOf(semiprimePartitions(n, 2, true)), b.get(n));
      final Z expected = n == 1 ? Z.ONE : Z.ZERO;
      assertEquals(expected, convolution(a, inverseA, n));
      assertEquals(expected, convolution(b, inverseB, n));
    }
  }

  public void testPrimeGapTransforms() {
    final int max = 160;
    final List<Z> a = terms(new A175851(), max);
    final List<Z> inverse = terms(new A305805(), max);
    final A305791 square = new A305791();
    assertEquals(Z.ONE, a.get(1));
    for (int n = 1; n <= max; ++n) {
      assertEquals(square.next(), convolution(a, a, n));
      assertEquals(n == 1 ? Z.ONE : Z.ZERO, convolution(a, inverse, n));
    }
  }

  private static boolean allowed(int n) {
    for (int p = 2; p <= n; ++p) {
      int e = 0;
      while (n % p == 0) {
        n /= p;
        if (++e >= p) {
          return false;
        }
      }
    }
    return true;
  }

  private static int restrictedPartitions(final int n, final int least) {
    if (n == 1) {
      return 1;
    }
    int result = 0;
    for (int d = least; d <= n; ++d) {
      if (n % d == 0 && allowed(d)) {
        result += restrictedPartitions(n / d, d);
      }
    }
    return result;
  }

  public void testRestrictedPartitions() {
    final A359778 a = new A359778();
    for (int n = 1; n <= 200; ++n) {
      assertEquals(Z.valueOf(restrictedPartitions(n, 2)), a.next());
    }
  }
}
