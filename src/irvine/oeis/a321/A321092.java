package irvine.oeis.a321;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A321092 Decimal expansion of the constant z that satisfies: CF(3*z, n) = CF(z, n) + 10, for n &gt;= 0, where CF(z, n) denotes the n-th partial denominator in the continued fraction expansion of z.
 * @author Gregory Morse
 */
public class A321092 extends DecimalExpansionSequence {

  protected A321092(final int offset, final Sequence cf) {
    super(offset, new CR() {
      private Z mP0 = Z.ZERO;
      private Z mQ0 = Z.ONE;
      private Z mP = Z.ONE;
      private Z mQ = Z.ZERO;

      @Override
      protected Z approximate(final int precision) {
        // Each convergent p/q has error below 1/q^2. Divide only at the requested precision.
        final int bits = Math.max(4, 4 - precision);
        while (2L * (mQ.bitLength() - 1) < bits) {
          final Z a = cf.next();
          final Z p = a.multiply(mP).add(mP0);
          final Z q = a.multiply(mQ).add(mQ0);
          mP0 = mP;
          mQ0 = mQ;
          mP = p;
          mQ = q;
        }
        return scale(mP.shiftLeft(bits).divide(mQ), -bits - precision);
      }
    });
  }

  /** Construct the sequence. */
  public A321092() {
    this(1, new A321091());
  }
}
