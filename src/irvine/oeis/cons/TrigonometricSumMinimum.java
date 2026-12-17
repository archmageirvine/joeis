package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;

/**
 * Minimum or first minimizer of a sum of consecutive sine and cosine harmonics.
 * @author Gregory Morse
 */
public class TrigonometricSumMinimum extends DecimalExpansionSequence {

  private static CR sum(final int n, final int sine, final int cosine, final CR x, final int derivative) {
    CR result = CR.ZERO;
    for (int k = 1; k <= n; ++k) {
      final CR angle = x.multiply(k);
      final CR term = angle.sin().multiply(sine).add(angle.cos().multiply(cosine));
      result = result.add(term.multiply(derivative == 0 ? 1 : derivative == 1 ? k : k * k));
    }
    return result;
  }

  private static CR minimum(final int n, final int sine, final int cosine, final boolean position) {
    final UnaryCrFunction derivative = new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return sum(n, -cosine, sine, x, 1);
      }
    };
    // A degree n trigonometric polynomial has at most 2n zeros per period.
    // Finding n disjoint negative-to-positive crossings therefore accounts for all minima.
    final CR radius = CR.PI.divide(128);
    final long triangle = (long) n * (n + 1) / 2;
    final CR variation = radius.multiply(triangle * triangle * (Math.abs(sine) + Math.abs(cosine)));
    // The first local minimum can be exactly zero. Start strictly above the range.
    CR best = CR.valueOf(2 * n + 1);
    CR where = CR.ZERO;
    int found = 0;
    CR left = radius.negate();
    int sign = derivative.execute(left).signum(-30);
    for (int j = 0; j < 128; ++j) {
      final CR right = radius.multiply(2L * j + 1);
      final int next = derivative.execute(right).signum(-30);
      if (sign < 0 && next > 0) {
        ++found;
        // For pure cosines the second half of the period repeats the first in reverse.
        if (sine != 0 || j <= 64) {
          // Bound the change in f'' by radius times the sum of the cubed frequencies.
          final CR middle = radius.multiply(2L * j);
          if (sum(n, -sine, -cosine, middle, 2).compareTo(variation, -30) <= 0) {
            throw new ArithmeticException("Unresolved stationary point");
          }
          final CR x = derivative.inverseMonotone(left, right).execute(CR.ZERO);
          final CR value = sum(n, sine, cosine, x, 0);
          if (value.compareTo(best) < 0) {
            best = value;
            where = x;
          }
        }
      }
      sign = next;
      left = right;
    }
    if (found != n) {
      throw new ArithmeticException("Incomplete isolation of minima");
    }
    return position ? where : best.negate();
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param n number of harmonics, from 2 through 6
   * @param sine coefficient of each sine
   * @param cosine coefficient of each cosine
   * @param position return the least positive minimizer rather than the magnitude of the minimum
   */
  protected TrigonometricSumMinimum(final int offset, final int n, final int sine, final int cosine, final boolean position) {
    super(offset, minimum(n, sine, cosine, position));
  }
}
