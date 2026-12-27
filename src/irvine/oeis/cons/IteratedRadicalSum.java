package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Sum of the distances from successive iterated radicals to their fixed point.
 * @author Gregory Morse
 */
public class IteratedRadicalSum extends DecimalExpansionSequence {

  /**
   * Iterate x to the square or cube root of x + d.
   * @param offset sequence offset
   * @param start starting value at least one
   * @param d positive increment
   * @param degree root degree
   */
  protected IteratedRadicalSum(final int offset, final CR start, final CR d, final int degree) {
    super(offset, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // On [1, infinity) the derivative is at most 1/2. Replacing the
        // limit by x(n) costs at most (n + 2) |x(1) - x(0)| / 2^(n-1).
        final int bits = Math.max(0, -precision);
        final int n = bits + Integer.SIZE - Integer.numberOfLeadingZeros(bits + 1) + 10;
        // Each rounded iterate is within four working units of its value.
        final int scale = bits + Integer.SIZE - Integer.numberOfLeadingZeros(n) + 6;
        final Z increment = d.getApprox(-scale);
        Z x = start.getApprox(-scale);
        Z sum = Z.ZERO;
        for (int k = 0; k < n; ++k) {
          sum = sum.add(x);
          x = x.add(increment).shiftLeft((degree - 1) * scale).root(degree);
        }
        return scale(x.multiply(n).subtract(sum).abs(), -scale - precision);
      }
    });
  }
}
