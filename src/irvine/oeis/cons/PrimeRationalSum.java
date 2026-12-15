package irvine.oeis.cons;

import java.util.Arrays;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Sum over primes of 1/((p-1)^a p^b (p+1)^c).
 * @author Gregory Morse
 */
public class PrimeRationalSum extends DecimalExpansionSequence {

  private static final int[] SMALL = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31};

  private static CR sum(final int a, final int b, final int c) {
    final int degree = a + b + c;
    if (degree < 2 || Math.abs(a) + Math.abs(c) > 6) {
      throw new IllegalArgumentException();
    }
    Q initial = Q.ZERO;
    for (final int p : SMALL) {
      initial = initial.add(new Q(p - 1).pow(-a).multiply(new Q(p).pow(-b)).multiply(new Q(p + 1).pow(-c)));
    }
    final CR head = CR.valueOf(initial);
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Expand x^degree / ((1-x)^a (1+x)^c) at x = 1/p.
        // For p > 31 the prime sum of p^(-n) is at most 33/32^n.
        // After Moebius inversion the absolute tail is bounded by
        // sum_{n > limit} 33*n*binomial(n+5,5)/32^n < 2^(-3*limit).
        final int limit = Math.max(32, (8 - precision) / 3);
        final Z[] coeff = new Z[limit + 1];
        Arrays.fill(coeff, Z.ZERO);
        if (degree <= limit) {
          coeff[degree] = Z.ONE;
        }
        for (int sign = 1; sign >= -1; sign -= 2) {
          final int exponent = sign == 1 ? a : c;
          for (int j = 0; j < Math.abs(exponent); ++j) {
            if (exponent > 0) {
              for (int k = degree + 1; k <= limit; ++k) {
                coeff[k] = coeff[k].signedAdd(sign > 0, coeff[k - 1]);
              }
            } else {
              for (int k = limit; k > degree; --k) {
                coeff[k] = coeff[k].signedAdd(sign < 0, coeff[k - 1]);
              }
            }
          }
        }
        CR result = head;
        for (int n = degree; n <= limit; ++n) {
          Z weight = Z.ZERO;
          for (int d = 1; d <= n / degree; ++d) {
            if (n % d == 0) {
              weight = weight.add(coeff[n / d].multiply(n / d).multiply(Functions.MOBIUS.i(d)));
            }
          }
          if (!weight.isZero()) {
            Q factor = Q.ONE;
            for (final int p : SMALL) {
              factor = factor.multiply(Q.ONE.subtract(new Q(1, Z.valueOf(p).pow(n))));
            }
            result = result.add(Zeta.zeta(n).multiply(factor).log().multiply(new Q(weight, n)));
          }
        }
        return result.getApprox(precision - 4).add(8).shiftRight(4);
      }
    };
  }

  /**
   * Construct the decimal expansion.
   * @param offset sequence offset
   * @param a exponent of p-1 in the denominator
   * @param b exponent of p in the denominator
   * @param c exponent of p+1 in the denominator
   */
  protected PrimeRationalSum(final int offset, final int a, final int b, final int c) {
    super(offset, sum(a, b, c));
  }
}
