package irvine.oeis.cons;

import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.Supplier;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Certified decimal expansions of rapidly converging products.
 * @author Gregory Morse
 */
public class RapidProductExpansion extends RealConstantSequence {

  private final Sequence mDigits;

  /**
   * Expand a product without its initial zero before the decimal point.
   * @param offset number of digits before the decimal point (0 for 0.1 &lt; x &lt; 1)
   * @param x the product
   */
  protected RapidProductExpansion(final int offset, final CR x) {
    super(offset, x);
    mDigits = new CertifiedDecimalExpansionSequence(offset == 0 ? x.multiply(10) : x);
  }

  @Override
  public Z next() {
    return mDigits.next();
  }

  private static Z rounded(final Z num, final Z den, final int precision) {
    return precision <= 0
      ? new Q(num.shiftLeft(-precision), den).round()
      : new Q(num, den.shiftLeft(precision)).round();
  }

  /**
   * Product of 1 + sign/(denominator * base^k), k starting at 0 or 1.
   * @param base integer base of absolute value at least 2
   * @param denominator positive denominator multiplier
   * @param sign 1 or -1
   * @param start starting exponent, 0 or 1
   * @return the product
   */
  protected static CR geometric(final int base, final int denominator, final int sign, final int start) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // P(a)=(1-a)P(a/base): successive series terms have ratio
        // sign*base^(1-start)/(denominator*(base^k - 1)).
        final long multiplier = (long) sign * (start == 0 ? base : 1);
        final int bits = Math.max(0, -precision) + 2;
        Z power = Z.ONE;
        Z sum = Z.ONE;
        Z term = Z.ONE;
        Z den = Z.ONE;
        for (int k = 1; ; ++k) {
          power = power.multiply(base);
          final Z factor = power.subtract(1).multiply(denominator);
          term = term.multiply(factor.signum() < 0 ? -multiplier : multiplier);
          final Z nextDen = den.multiply(factor.abs());
          // All subsequent ratios have modulus below 1/2 once k >= 2.
          if (k >= 2 && term.abs().shiftLeft(bits).compareTo(nextDen) < 0) {
            return rounded(sum, den, precision);
          }
          sum = sum.multiply(factor.abs()).add(term);
          den = nextDen;
        }
      }
    };
  }

  /**
   * Product of 1 plus or minus the reciprocal of each denominator.
   * @param denominators factory for a fresh nondecreasing stream, with
   *                     the denominator at least doubling every stride steps
   * @param subtract true if the factor at the given zero-based position is reduced
   * @param stride number of steps for the doubling bound
   * @return the product
   */
  protected static CR reciprocals(final Supplier<Supplier<Z>> denominators, final IntPredicate subtract, final int stride) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final Supplier<Z> next = denominators.get();
        final long tail = 2L * stride;
        final int bits = Math.max(0, -precision) + 2;
        Z num = Z.ONE;
        Z den = Z.ONE;
        for (int k = 0; ; ++k) {
          final Z d = next.get();
          // Sum of remaining reciprocal denominators <= tail/d.
          // The relative error of the remaining product is <= tail/(d-tail).
          if (d.compareTo(Z.valueOf(tail)) > 0
            && num.multiply(tail).shiftLeft(bits).compareTo(den.multiply(d.subtract(tail))) < 0) {
            return rounded(num, den, precision);
          }
          num = num.multiply(d.add(subtract.test(k) ? -1 : 1));
          den = den.multiply(d);
        }
      }
    };
  }

  /**
   * Product with explicitly indexed reciprocal denominators.
   * @param denominator denominator function
   * @param start first index
   * @param subtract whether to subtract the reciprocal at each index
   * @param stride steps for the doubling bound
   * @return the product
   */
  protected static CR reciprocals(final IntFunction<Z> denominator, final int start, final IntPredicate subtract, final int stride) {
    return reciprocals(() -> new Supplier<Z>() {
      private int mN = start;

      @Override
      public Z get() {
        return denominator.apply(mN++);
      }
    }, k -> subtract.test(k + start), stride);
  }

  /**
   * Product with reciprocal denominators drawn from a sequence.
   * @param denominators factory for a fresh sequence
   * @param subtract whether to subtract the reciprocal at each position
   * @param stride steps for the doubling bound
   * @return the product
   */
  protected static CR reciprocalSequence(final Supplier<Sequence> denominators, final IntPredicate subtract, final int stride) {
    return reciprocals(() -> denominators.get()::next, subtract, stride);
  }
}
