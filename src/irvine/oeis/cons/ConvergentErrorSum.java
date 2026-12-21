package irvine.oeis.cons;

import java.util.function.IntUnaryOperator;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Sum of errors of simple continued fraction convergents.
 * @author Gregory Morse
 */
public class ConvergentErrorSum extends DecimalExpansionSequence {

  /**
   * Construct the sequence.
   * @param offset decimal offset
   * @param x irrational number
   * @param quotients partial quotients starting at index zero
   * @param side -1 for lower convergents, 1 for upper, 0 for both
   */
  public ConvergentErrorSum(final int offset, final CR x, final IntUnaryOperator quotients, final int side) {
    super(offset, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Denominators double at least every two steps. The omitted errors
        // are bounded by the sum of 1/q^2, hence by 3/q^2 at the first omission.
        final int bits = Math.max(0, -precision) + 8;
        final int guard = Integer.SIZE - Integer.numberOfLeadingZeros(bits);
        final Z scaled = x.getApprox(-bits - guard);
        Z p0 = Z.ZERO;
        Z p1 = Z.ONE;
        Z q0 = Z.ONE;
        Z q1 = Z.ZERO;
        Z sum = Z.ZERO;
        for (int k = 0; ; ++k) {
          final int a = quotients.applyAsInt(k);
          final Z p = p1.multiply(a).add(p0);
          final Z q = q1.multiply(a).add(q0);
          if (2 * (q.bitLength() - 1) >= bits) {
            return sum.shiftRight(bits + guard + precision);
          }
          if (side == 0 || side == ((k & 1) == 0 ? -1 : 1)) {
            sum = sum.add(p.shiftLeft(bits + guard).divide(q).subtract(scaled).abs());
          }
          p0 = p1;
          p1 = p;
          q0 = q1;
          q1 = q;
        }
      }
    });
  }
}
