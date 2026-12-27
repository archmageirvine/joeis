package irvine.math.cr;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Reciprocal prime sums for the nonprincipal characters modulo 3 and 4.
 * @author Gregory Morse
 */
public final class PrimeCharacterSum {

  private PrimeCharacterSum() { }

  // Generating functions for eta and the two characters are 1/D(x)
  // with D = 1+x, 1+x+x^2 and 1+x^2, respectively. Replace 1/D by
  // (1-(1-D/b)^n)/D, where b = D(1). In the Mellin integral the
  // relative error is at most (1-1/b)^n, uniformly for s >= 1.
  private static Z[] weights(final int q, final int n) {
    final int b = q == 3 ? 3 : 2;
    final Z[] w = new Z[(q == 2 ? 1 : 2) * n + 1];
    Arrays.fill(w, Z.ZERO);
    Z scale = Z.ONE;
    for (int j = 0; j < n; ++j) {
      for (int i = (q == 2 ? 1 : 2) * j; i > 0; --i) {
        Z v = w[i].multiply(b - 1);
        if (q != 4) {
          v = v.subtract(w[i - 1]);
        }
        if (q != 2 && i >= 2) {
          v = v.subtract(w[i - 2]);
        }
        w[i] = v;
      }
      w[0] = w[0].multiply(b - 1).add(scale);
      scale = scale.multiply(b);
    }
    return w;
  }

  private static Z advance(final Z[] w) {
    Z sum = w[0];
    for (int i = 1; i < w.length; ++i) {
      w[i] = w[i].divide(i + 1);
      sum = sum.add(w[i]);
    }
    return sum;
  }

  /**
   * Sum of reciprocals of primes congruent to -1 minus those congruent
   * to +1, taken in order of increasing primes.
   * @param q modulus, 3 or 4
   * @return the difference
   */
  public static CR difference(final int q) {
    if (q != 3 && q != 4) {
      throw new IllegalArgumentException();
    }
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = Math.max(0, -precision);
        final int n = bits + 16 + 3 * Z.valueOf(bits + 32).bitLength();
        final int m = q == 3 ? 2 * n : n;
        final Z[] eta = weights(2, n);
        final Z[] chi = weights(q, m);
        final Z divisor = Z.valueOf(q == 3 ? 3 : 2).pow(m);
        // Mobius inversion gives -sum mu(s) log L(s,chi^s)/s.
        // For even s the principal character omits a single prime.
        Z sum = Z.ZERO;
        for (int s = 1; s <= n; ++s) {
          final Z a = advance(eta);
          final Z b = advance(chi);
          final int mu = Functions.MOBIUS.i(s);
          if (mu != 0) {
            final CR l;
            if ((s & 1) == 1) {
              l = CR.valueOf(b).divide(divisor);
            } else {
              final Z p = Z.valueOf(q == 3 ? 3 : 2).pow(s);
              l = CR.valueOf(a).shiftRight(n).multiply(p.subtract(1)).divide(p).divide(CR.ONE.subtract(CR.ONE.shiftRight(s - 1)));
            }
            sum = sum.subtract(l.log().getApprox(-n).divide(s).multiply(mu));
          }
        }
        return sum.shiftRight(n + precision - 1).add(1).shiftRight(1);
      }
    };
  }
}
