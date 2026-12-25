package irvine.oeis.cons;

import java.math.BigInteger;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Harmonic series restricted to a specified number of occurrences of one digit.
 * @author Gregory Morse
 */
public class RestrictedDigitHarmonicSeries extends DecimalExpansionSequence {
  private static final int PREFIX_LIMIT = 1000;

  private static int occurrences(int n, final int digit) {
    int count = 0;
    while (n > 0) {
      if (n % 10 == digit) {
        ++count;
      }
      n /= 10;
    }
    return count;
  }

  private static CR sum(final int digit, final int copies) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 8) {
          return Z.ZERO;
        }
        final int guard = 16;
        final int work = precision - guard;
        final BigInteger unit = BigInteger.ONE.shiftLeft(-work);
        final int degree = (8 - work) / 7;
        // The measure of suffixes with exactly j copies has mass 10.
        // Use the moments of y=2*x-1; prefixing d sends y to (y+2*d-9)/10.
        final BigInteger[] allowed = new BigInteger[degree + 1];
        final BigInteger[] distinguished = new BigInteger[degree + 1];
        for (int j = 0; j <= degree; ++j) {
          distinguished[j] = BigInteger.valueOf(2L * digit - 9).pow(j);
          BigInteger s = distinguished[j].negate();
          for (int d = 0; d < 10; ++d) {
            s = s.add(BigInteger.valueOf(2L * d - 9).pow(j));
          }
          allowed[j] = s;
        }
        final BigInteger[][] moments = new BigInteger[copies + 1][degree + 1];
        for (final BigInteger[] m : moments) {
          m[0] = unit.multiply(BigInteger.TEN);
        }
        BigInteger divisor = BigInteger.TEN;
        for (int j = 1; j <= degree; ++j) {
          divisor = divisor.multiply(BigInteger.TEN);
          final BigInteger denominator = divisor.subtract(BigInteger.valueOf(9));
          for (int c = 0; c <= copies; ++c) {
            BigInteger value = c == 0 ? divisor.shiftLeft(-work) : moments[c - 1][j];
            if (c == 0 && (j & 1) != 0) {
              value = value.negate();
            }
            BigInteger choose = BigInteger.ONE;
            for (int k = 0; k < j; ++k) {
              BigInteger t = moments[c][k].multiply(allowed[j - k]);
              if (c > 0) {
                t = t.add(moments[c - 1][k].multiply(distinguished[j - k]));
              }
              value = value.add(choose.multiply(t));
              choose = choose.multiply(BigInteger.valueOf(j - k)).divide(BigInteger.valueOf(k + 1L));
            }
            moments[c][j] = value.divide(denominator);
          }
        }
        BigInteger total = BigInteger.ZERO;
        for (int n = 1; n < PREFIX_LIMIT; ++n) {
          final int count = occurrences(n, digit);
          if (n < 100) {
            if (count == copies) {
              total = total.add(unit.divide(BigInteger.valueOf(n)));
            }
          } else if (count <= copies) {
            final BigInteger[] m = moments[copies - count];
            final BigInteger den = BigInteger.valueOf(2L * n + 1);
            BigInteger t = BigInteger.ZERO;
            // 1/(n+x) = 2/(2*n+1) * sum_j (-y/(2*n+1))^j.
            // With n >= 100 the omitted tail is < 100*128^(-degree-1).
            for (int j = degree; j >= 0; --j) {
              t = m[j].subtract(t.divide(den));
            }
            total = total.add(t.shiftLeft(1).divide(den));
          }
        }
        return scale(Z.valueOf(total), -guard);
      }
    };
  }

  /**
   * Choose the distinguished digit and its multiplicity.
   * @param offset sequence offset
   * @param digit distinguished digit
   * @param copies exact multiplicity
   */
  protected RestrictedDigitHarmonicSeries(final int offset, final int digit, final int copies) {
    super(offset, sum(digit, copies));
  }
}
