package irvine.oeis.a084;

import java.util.Arrays;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A084892 Decimal expansion of Product_{j&gt;=1, j!=2} zeta(j/2) (negated).
 * @author Gregory Morse
 */
public class A084892 extends DecimalExpansionSequence {

  protected A084892(final int offset, final int d) {
    super(offset, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int bits = Math.max(0, -precision);
        // For d=2,3 the eta-to-zeta multiplier is bounded by 5. Beyond
        // j=3d, zeta(j/d)-1 <= 2^(1-j/d). Allow for O(p^3) accumulated
        // rounding errors and the bounded partial products.
        final int p = bits + 48 + 3 * Z.valueOf(bits + 64).bitLength();
        final Z unit = Z.ONE.shiftLeft(p);
        final Z scale = unit.pow(d);
        final Z[] ratios = new Z[p];
        final Z[] powers = new Z[p];
        final Z[] weights = new Z[p];
        Arrays.fill(powers, unit);
        // First p terms of Euler's transformation of the alternating
        // zeta series; each finite difference is in [0,1] and the
        // truncation error is at most 2^-p, uniformly in j.
        Z binomial = Z.ONE;
        Z tail = unit;
        for (int k = 0; k < p; ++k) {
          ratios[k] = scale.divide(k + 1).root(d);
          tail = tail.subtract(binomial);
          weights[k] = (k & 1) == 0 ? tail : tail.negate();
          binomial = binomial.multiply(p - k).divide(k + 1);
        }
        Z prod = unit;
        for (int j = 1; j <= p * d; ++j) {
          Z eta = Z.ZERO;
          for (int k = 0; k < p && !powers[k].isZero(); ++k) {
            powers[k] = powers[k].multiply(ratios[k]).shiftRight(p);
            eta = eta.add(weights[k].multiply(powers[k]));
          }
          if (j != d) {
            prod = prod.multiply(eta.shiftRight(p)).divide(unit.subtract(powers[1].multiply2()).abs());
          }
        }
        return prod.shiftRight(p + precision - 1).add(1).shiftRight(1);
      }
    });
  }

  /** Construct the sequence. */
  public A084892() {
    this(2, 2);
  }
}
