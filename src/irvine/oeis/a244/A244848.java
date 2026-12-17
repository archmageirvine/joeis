package irvine.oeis.a244;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A244848 Least number k &gt; 0 such that 2^k begins with exactly n consecutive decreasing digits.
 * @author Georg Fischer
 */
public class A244848 extends FiniteSequence {

  private static final int BITS = 128;
  private static final Z SCALE = Z.ONE.shiftLeft(BITS);
  private static final Z ERROR = Z.ONE.shiftLeft(50);

  // Least positive k with k*a mod m in the inclusive interval [lo, hi].
  private static Z first(final Z a, final Z m, final Z lo, final Z hi) {
    if (a.multiply2().compareTo(m) > 0) {
      return first(m.subtract(a), m, m.subtract(hi), m.subtract(lo));
    }
    final Z k = lo.subtract(1).divide(a).add(1);
    if (k.multiply(a).compareTo(hi) <= 0) {
      return k;
    }
    // No multiple of a lies in the interval. Find the first translate
    // by q*m containing one, i.e. -q*m mod a must lie in [lo mod a, hi mod a].
    final Z q = first(m.negate().mod(a), a, lo.mod(a), hi.mod(a));
    return q.multiply(m).add(lo).subtract(1).divide(a).add(1);
  }

  private static Z boundary(final long digits, final int n) {
    return CR.valueOf(digits).log10().getApprox(-BITS).subtract(SCALE.multiply(n));
  }

  private static Z least(final Z log, final int n, final int step) {
    Z best = ERROR;
    for (int d = 1; d <= 9; ++d) {
      final int last = d + step * (n - 1);
      if (last >= 0 && last <= 9) {
        long prefix = 0;
        for (int j = 0; j < n; ++j) {
          prefix = 10 * prefix + d + j * step;
        }
        // Exclude the next digit that would continue the run.
        final int skip = last + step;
        final long start = 10 * prefix;
        final long stop = start + 10;
        final long split = skip < 0 || skip > 9 ? stop : start + skip;
        for (int part = 0; part < 2; ++part) {
          final long left = part == 0 ? start : split + 1;
          final long right = part == 0 ? split : stop;
          if (left < right) {
            final Z lo = boundary(left, n);
            final Z hi = boundary(right, n);
            // Each scaled logarithm has error < 1. For k < ERROR, the
            // enlarged interval cannot miss a hit. Require an interior witness.
            final Z k = first(log, SCALE, lo.subtract(ERROR), hi.add(ERROR));
            if (k.compareTo(best) < 0) {
              final Z r = k.multiply(log).mod(SCALE);
              if (r.compareTo(lo.add(ERROR)) <= 0 || r.compareTo(hi.subtract(ERROR)) >= 0) {
                throw new ArithmeticException("Insufficient precision");
              }
              best = k;
            }
          }
        }
      }
    }
    if (best.equals(ERROR)) {
      throw new ArithmeticException("Exponent out of range");
    }
    return best;
  }

  private static Z[] firsts(final int base, final int step) {
    final Z[] res = new Z[step > 0 ? 9 : 10];
    // Check short powers directly so that absent digits are not treated as zeros.
    Z power = Z.ONE;
    for (int k = 1; k <= 40; ++k) {
      power = power.multiply(base);
      final String s = power.toString();
      int n = 1;
      while (n < s.length() && s.charAt(n) - s.charAt(n - 1) == step) {
        ++n;
      }
      if (res[n - 1] == null) {
        res[n - 1] = Z.valueOf(k);
      }
    }
    final Z log = CR.valueOf(base).log10().getApprox(-BITS);
    for (int n = 1; n <= res.length; ++n) {
      if (res[n - 1] == null) {
        res[n - 1] = least(log, n, step);
      }
    }
    return res;
  }

  protected A244848(final int base, final int step) {
    super(1, FINITE, firsts(base, step));
  }

  /** Construct the sequence. */
  public A244848() {
    this(2, -1);
  }
}
