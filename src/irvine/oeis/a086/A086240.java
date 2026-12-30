package irvine.oeis.a086;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A086240 Decimal expansion of Sum_{k&gt;=2} (p mod 4 - 2)/p^2 where p=prime(k).
 * @author Gregory Morse
 */
public class A086240 extends RapidZetaSum {

  private static CR beta(final int s) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 0) {
          return Z.ZERO;
        }
        // Euler transform of 1 - 3^(-s) + 5^(-s) - ... .
        // The terms are moments on [0,1], so n differences leave error <= 2^(-n).
        final int n = 4 - precision;
        final int guard = 4 + Integer.SIZE - Integer.numberOfLeadingZeros(n);
        Z weight = Z.ONE.shiftLeft(n).subtract(1);
        Z binom = Z.ONE;
        Z sum = Z.ZERO;
        for (int j = 0; j < n; ++j) {
          final Z t = weight.shiftLeft(guard).divide(Z.valueOf(2L * j + 1).pow(s));
          if (t.isZero()) {
            break;
          }
          sum = sum.signedAdd((j & 1) == 0, t);
          binom = binom.multiply(n - j).divide(j + 1);
          weight = weight.subtract(binom);
        }
        return scale(sum, -guard - 4);
      }
    };
  }

  // Mobius inversion of log L(s, chi) for the nonprincipal character mod 4.
  private static CR term(final int k) {
    final int mu = Functions.MOBIUS.i(k);
    if (mu == 0) {
      return CR.ZERO;
    }
    final int s = 2 * k;
    final CR l = (k & 1) == 1 ? beta(s) : zeta(s).multiply(CR.ONE.subtract(CR.valueOf(Z.ONE.shiftLeft(s)).inverse()));
    return l.log().multiply(-mu).divide(k);
  }

  /** Construct the sequence. */
  public A086240() {
    super(0, CR.ZERO, 1, A086240::term);
  }
}
