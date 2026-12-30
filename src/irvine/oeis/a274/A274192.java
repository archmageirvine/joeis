package irvine.oeis.a274;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A274192 Decimal expansion of limiting ratio described in Comments.
 * @author Gregory Morse
 */
public class A274192 extends DecimalExpansionSequence {

  // Column k has g.f. J(k)/((1-x)J(0)), with J(k) = sum c(j)*x^(k*q^j).
  // Substituting J(k) = x*(J(k-1)+J(q*k)) gives the term ratio below.
  private static final class Denominator extends UnaryCrFunction {
    private final int mQ;

    private Denominator(final int q) {
      mQ = q;
    }

    @Override
    public CR execute(final CR x) {
      return new CR() {
        @Override
        protected Z approximate(final int precision) {
          // Multiply J(0) by 1-x^(q-1). The terms after x^q decrease
          // alternately on the root bracket, so the first omission bounds the tail.
          CR term = x.pow(mQ);
          CR sum = CR.ONE.subtract(x.pow(mQ - 1)).subtract(term);
          for (long d = (long) mQ * mQ; ; d = Math.multiplyExact(d, mQ)) {
            term = term.multiply(x.pow(d)).divide(CR.ONE.subtract(x.pow(d - 1)));
            if (term.getApprox(precision - 4).isZero()) {
              return CR.scale(sum.getApprox(precision - 4), -4);
            }
            sum = sum.add(term);
            term = term.negate();
          }
        }
      };
    }
  }

  static CR radius(final int q) {
    final int lower = q == 2 ? 67 : 77;
    return new Denominator(q).inverseMonotone(CR.valueOf(lower).divide(100), CR.valueOf(lower + 1).divide(100)).execute(CR.ZERO);
  }

  /** Construct the sequence. */
  public A274192() {
    this(2);
  }

  /**
   * Construct the sequence.
   * @param q column multiplier (2 or 3)
   */
  protected A274192(final int q) {
    super(1, radius(q).inverse());
  }
}
