package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.recur.ComplementaryPair;

/**
 * Limiting ratio for a complementary convolution recurrence.
 * @author Gregory Morse
 */
public class ComplementaryConvolutionRatio extends DecimalExpansionSequence {
  private static final class Ratio extends CR {
    private final ComplementaryPair mPair;

    private Ratio(final ComplementaryPair pair) {
      mPair = pair;
    }

    private Z evaluate(final Z r, final Z[] coefficients, final int bits) {
      Z value = Z.ZERO;
      for (int j = coefficients.length - 1; j >= 0; --j) {
        value = coefficients[j].add(value).shiftLeft(bits).divide(r);
      }
      return value;
    }

    @Override
    protected Z approximate(final int precision) {
      // The convolution yields a generating function with denominator 1-x*B(x).
      // For the supported parameters its positive simple pole is not canceled.
      // All coefficients of B are positive, so there is no other dominant pole.
      final int bits = Math.max(32, -precision + 12);
      final Z one = Z.ONE.shiftLeft(bits);
      int length = bits + 1;
      // b(j) <= 2*j+3 by the mex rule. For r >= 2 the omitted tail
      // of sum b(j)/r^(j+1) is at most (2*length+5)/2^length.
      while (Z.valueOf(2L * length + 5).bitLength() + bits > length) {
        ++length;
      }
      final Z[] coefficients = new Z[length];
      for (int j = 0; j < length; ++j) {
        coefficients[j] = mPair.complement(j).shiftLeft(bits);
      }
      // The sum exceeds one at r=2 (b(j) >= j+1) and is below one at r=8.
      Z low = one.multiply2();
      Z high = one.shiftLeft(3);
      while (high.subtract(low).compareTo(2) > 0) {
        final Z mid = low.add(high).divide2();
        final Z v = evaluate(mid, coefficients, bits);
        // Horner roundoff is below 2 units, plus 1 unit for the omitted tail.
        if (v.compareTo(one) > 0) {
          low = mid;
        } else if (v.add(3).compareTo(one) < 0) {
          high = mid;
        } else {
          // The derivative magnitude is at least b(0)/8^2 >= 1/64.
          // Thus mid is within 192 units at the working scale.
          return CR.scale(mid, -bits - precision);
        }
      }
      return CR.scale(low.add(high).divide2(), -bits - precision);
    }
  }

  /**
   * Choose the complementary convolution and its initial values.
   * @param first a(0)
   * @param second a(1)
   * @param complement b(0)
   * @param initial first first-column index in the convolution
   * @param bias constant additive term
   * @param linear coefficient of the additive index term
   */
  protected ComplementaryConvolutionRatio(final int first, final int second, final int complement, final int initial,
                                           final int bias, final int linear) {
    super(1, new Ratio(new ComplementaryPair(first, second, complement, initial, bias, linear)));
  }
}
