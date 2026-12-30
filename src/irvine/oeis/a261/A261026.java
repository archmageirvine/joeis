package irvine.oeis.a261;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A261026 Decimal expansion of Cl_2(3*Pi/4), where Cl_2 is the Clausen function of order 2.
 * @author Gregory Morse
 */
public class A261026 extends DecimalExpansionSequence {

  // atanh(1/sqrt(q)) by Horner's rule with ratio 1/q <= 1/2.
  private static CR atanhReciprocalRoot(final int q) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = 40 - Math.min(0, precision);
        final int shift = 31 - Integer.numberOfLeadingZeros(q);
        Z sum = Z.ZERO;
        for (int j = bits / shift; j >= 0; --j) {
          sum = sum.shiftLeft(shift).divide(q).add(Z.ONE.shiftLeft(bits - j * shift).divide(2L * j + 1));
        }
        return scale(sum, -bits - precision);
      }
    }.divide(CR.valueOf(q).sqrt());
  }

  private static final CR HALF_LOG_TWO = atanhReciprocalRoot(9);

  // The arcsine series of A096418, with y = 2 sin(x/2) = sqrt(2 - sqrt(d)).
  // Evaluate backwards in the basis 1, -sqrt(d), avoiding a full precision
  // multiplication by y^2/4 at every step.
  private static CR clausen(final int d, final int denominator) {
    final CR root = CR.valueOf(d).sqrt();
    final CR y = CR.TWO.subtract(root).sqrt();
    final CR sum = new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = 40 - Math.min(0, precision);
        final int shift = d == 0 ? 1 : 2;
        Z a = Z.ZERO;
        Z b = Z.ZERO;
        // The ratio is at most 1/2 for d = 0 and at most 1/4 for d = 1, 2.
        // Drop shift bits per level: after weighting, each truncation
        // costs at most four units in the last place. The 40 guard bits
        // cover all levels, and the conjugate ratio is also below one.
        for (int j = bits / shift; j >= 0; --j) {
          final Z unit = Z.ONE.shiftLeft(bits - shift * j);
          final long k = 2L * j + 1;
          final long divisor = k + 1;
          final Z next = (d == 2 ? a.add(b).multiply2() : a).multiply(k).divide(divisor).add(unit.divide(k * k));
          if (d == 2) {
            b = b.multiply2().add(a).multiply(k).divide(divisor);
          }
          a = next;
        }
        return scale(d == 2 ? a.subtract(b.multiply(root.getApprox(-bits)).shiftRight(bits)) : a, -bits - precision);
      }
    };
    if (d == 1) {
      return sum;
    }
    // log(2-sqrt(2)) = log(2)/2 - atanh(1/sqrt(2)).
    final CR logY = d == 0 ? HALF_LOG_TWO : HALF_LOG_TWO.subtract(atanhReciprocalRoot(2)).divide(2);
    return y.multiply(sum).subtract(CR.PI.divide(denominator).multiply(logY));
  }

  // Duplication and triplication of Cl_2 give Cl_2(Pi/6) and
  // Cl_2(5 Pi/6) as 2 G/3 +/- Cl_2(Pi/3)/4, where G is Catalan.
  static final CR CATALAN = clausen(0, 2);
  static final CR QUARTER = clausen(1, 3).divide(4);

  /** Construct the sequence. */
  public A261026() {
    super(0, clausen(2, 4).subtract(CATALAN.divide(2)));
  }
}
