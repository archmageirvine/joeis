package irvine.oeis.a307;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A307586 Numbers k such that the determinant of the Vandermonde matrix of their digits is equal to sigma(k), the sum of divisors of k.
 * @author Georg Fischer, Gregory Morse
 */
public class A307586 extends FiniteSequence {

  // For d distinct digits the absolute determinant is >= 1!2!... (d-1)!,
  // exceeding sigma(n) <= n*(1+log(n)) and phi(n) for 8 <= d <= 10.
  private static void search(final TreeSet<Integer> values, final boolean phi, final int n, final long det, final int depth) {
    if (phi ? det > 0 && det <= n && Functions.PHI.l(n) == det : det >= n && det <= 18L * n && Functions.SIGMA1.l(n) == det) {
      values.add(n);
    }
    if (depth < 7) {
      for (int d = 0; d < 10; ++d) {
        long t = det;
        for (int m = n; m > 0; m /= 10) {
          t *= d - m % 10;
        }
        if (t != 0) {
          search(values, phi, 10 * n + d, t, depth + 1);
        }
      }
    }
  }

  A307586(final boolean phi) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>();
    for (int n = 1; n <= 9; ++n) {
      search(values, phi, n, 1, 1);
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A307586() {
    this(false);
  }
}
