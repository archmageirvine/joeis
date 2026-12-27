package irvine.oeis.a081;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A081087 Decimal expansion of the number whose simple continued fraction (A081086) has the smallest partial quotients such that the fractional remainders sum to unity.
 * @author Gregory Morse
 */
public class A081087 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A081087() {
    super(0, new CR() {
      private final A081086 mTerms = new A081086();
      private Z mP0 = Z.ONE;
      private Z mQ0 = Z.ZERO;
      private Z mP = Z.ZERO;
      private Z mQ = Z.ONE;

      @Override
      protected Z approximate(final int precision) {
        // The partial quotients grow doubly exponentially. Stop as soon
        // as the convergent error bound 1/q^2 meets the requested precision.
        while (2 * mQ.bitLength() < 6 - precision) {
          final Z a = mTerms.next();
          final Z p = mP.multiply(a).add(mP0);
          final Z q = mQ.multiply(a).add(mQ0);
          mP0 = mP;
          mQ0 = mQ;
          mP = p;
          mQ = q;
        }
        return scale(CR.valueOf(new Q(mP, mQ)).getApprox(precision - 3), -3);
      }
    });
  }
}
