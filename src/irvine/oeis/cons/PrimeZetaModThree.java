package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Prime zeta sums in either reduced residue class modulo three.
 * @author Gregory Morse
 */
public class PrimeZetaModThree extends RapidZetaSum {

  private static CR characterSum(final int s) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 0) {
          return Z.ZERO;
        }
        if (s > 1 - precision) {
          return Z.ONE.shiftLeft(-precision);
        }
        if (s >= 16 && -precision <= 6L * s) {
          final Z unit = Z.ONE.shiftLeft(10 - precision);
          Z sum = unit;
          for (int j = 2; j <= 128; ++j) {
            if (j % 3 != 0) {
              final Z t = unit.divide(Z.valueOf(j).pow(s));
              if (t.isZero()) {
                break;
              }
              sum = j % 3 == 1 ? sum.add(t) : sum.subtract(t);
            }
          }
          return scale(sum, -10);
        }
        // Replace x^j by (j+1)^(-s), a moment on [0,1]. Approximate
        // 1/(1+x+x^2) by (1-((1-x-x^2)/2)^n)/(1+x+x^2):
        // the uniform error is at most 2^(-n).
        final int n = 4 - precision;
        final int guard = 4 + Integer.SIZE - Integer.numberOfLeadingZeros(n);
        Z prev = Z.ZERO;
        Z c = Z.ONE;
        Z u = Z.ZERO;
        Z v = Z.ZERO;
        Z sum = Z.ZERO;
        for (int j = 0; j <= 2 * n - 2; ++j) {
          final Z w = (j == 0 ? Z.ONE.shiftLeft(n) : Z.ZERO).subtract(c).subtract(u).subtract(v);
          sum = sum.add(w.shiftLeft(guard).divide(Z.valueOf(j + 1).pow(s)));
          u = v;
          v = w;
          // Coefficients of (1-x-x^2)^n by logarithmic differentiation.
          final Z next = c.multiply(j - n).add(prev.multiply(j - 1 - 2L * n)).divide(j + 1);
          prev = c;
          c = next;
        }
        return scale(sum, -guard - 4);
      }
    };
  }

  private static CR term(final int s, final int residue, final int k) {
    final int mu = Functions.MOBIUS.i(k);
    if (mu == 0 || (residue == 2 && (k & 1) == 0)) {
      return CR.ZERO;
    }
    // Mobius inversion of log L(s, chi); even powers of chi are principal.
    final int t = s * k;
    final CR principal = zeta(t).multiply(CR.ONE.subtract(CR.valueOf(Z.THREE.pow(t)).inverse())).log();
    if ((k & 1) == 0) {
      return principal.multiply(mu).divide(k);
    }
    final CR log = characterSum(t).log();
    return (residue == 1 ? principal.add(log) : principal.subtract(log)).multiply(mu).divide(2L * k);
  }

  /**
   * Construct the prime sum.
   * @param s exponent
   * @param residue residue class modulo three
   */
  protected PrimeZetaModThree(final int s, final int residue) {
    super(0, CR.ZERO, 1, k -> term(s, residue, k));
  }
}
