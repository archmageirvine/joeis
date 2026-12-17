package irvine.oeis.a050;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A050950 Discriminants of real quadratic fields with class number 1 and related continued fraction period length of 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A050950 extends FiniteSequence {

  // Mollin, Quadratics, Appendix A: the tables for periods up to 24
  // and class numbers 1 and 2 have squarefree radicands below 250000.
  private static final int LIMIT = 250000;
  private static final int MAX_PERIOD = 24;

  // Return the period of the principal reduced irrational, or 0 if too long.
  private static int period(final int d, final int root) {
    final int start = root - ((root ^ d) & 1);
    int b = start;
    int a = 1;
    for (int k = 1; k <= MAX_PERIOD; ++k) {
      b = 2 * a * ((root + b) / (2 * a)) - b;
      a = (d - b * b) / (4 * a);
      if (a == 1 && b == start) {
        return k;
      }
    }
    return 0;
  }

  // Count each reduced ideal cycle once, at its least pair (a,b).
  private static boolean isFirst(final int d, final int root, final int a, final int b) {
    int u = a;
    int v = b;
    do {
      v = 2 * u * ((root + v) / (2 * u)) - v;
      u = (d - v * v) / (4 * u);
      if (u < a || (u == a && v < b)) {
        return false;
      }
    } while (u != a || v != b);
    return true;
  }

  private static int discriminant(final int n) {
    return n % 4 == 1 ? n : 4 * n;
  }

  private static int[] tabulate() {
    final boolean[] repeated = new boolean[LIMIT];
    for (int k = 2; k * k < LIMIT; ++k) {
      for (int j = k * k; j < LIMIT; j += k * k) {
        repeated[j] = true;
      }
    }
    final int[] periods = new int[4 * LIMIT];
    for (int n = 2; n < LIMIT; ++n) {
      if (!repeated[n]) {
        final int d = discriminant(n);
        periods[d] = period(d, (int) Math.sqrt(d));
      }
    }
    // (sqrt(d)+b)/(2a) is reduced iff d=b^2+4ac with |a-c| < b.
    final int[] classes = new int[periods.length];
    for (int b = 1; b * b < periods.length; ++b) {
      for (int a = 1; a * a < periods.length; ++a) {
        final int end = Math.min(a + b - 1, (periods.length - 1 - b * b) / (4 * a));
        for (int c = Math.max(1, a - b + 1); c <= end; ++c) {
          final int d = b * b + 4 * a * c;
          if (periods[d] != 0 && classes[d] <= 2 && isFirst(d, (int) Math.sqrt(d), a, b)) {
            ++classes[d];
          }
        }
      }
    }
    final int[] res = new int[LIMIT];
    for (int n = 2; n < LIMIT; ++n) {
      final int d = discriminant(n);
      res[n] = classes[d] * MAX_PERIOD + periods[d];
    }
    return res;
  }

  private static final int[] TABLE = tabulate();

  protected A050950(final int h, final int length) {
    super(1, FINITE, new Z[0]);
    for (int n = 2; n < TABLE.length; ++n) {
      if (TABLE[n] == h * MAX_PERIOD + length) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A050950() {
    this(1, 1);
  }
}
