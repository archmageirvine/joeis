package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197009 Decimal expansion of the slope of the line y=mx which meets the curve y=cos(x+1) orthogonally over the interval [0, 2*Pi] (as in A197006).
 * @author Gregory Morse
 */
public class A197009 extends DecimalExpansionSequence {

  // Reduce the argument before using the cosine series at high precision.
  private static CR cosine(final CR x) {
    final int halvings = 64;
    CR c = x.shiftRight(halvings).cos();
    for (int k = 0; k < halvings; ++k) {
      c = c.multiply(c).shiftLeft(1).subtract(CR.ONE);
    }
    return c;
  }

  // With t = Pi - 2(x+1), the normal through the origin gives
  // t + sin(t) = Pi - 2 and its slope is 1/cos(t/2).
  private static final CR ANGLE = new CR() {
    @Override
    protected Z approximate(final int precision) {
      final CR target = CR.PI.subtract(CR.TWO);
      CR t = CR.HALF;
      // The root lies between 1/2 and 3/4. On [0,1] the derivative
      // is at least 1 and the absolute second derivative at most 1,
      // so each Newton step squares the error and halves it.
      for (int bits = 2; bits < 3 - precision; ) {
        bits = Math.min(2 * bits, 3 - precision);
        final CR cos = cosine(t);
        final CR sin = CR.ONE.subtract(cos.multiply(cos)).sqrt();
        final CR next = t.add(target.subtract(t).subtract(sin).divide(CR.ONE.add(cos)));
        t = CR.valueOf(next.getApprox(-bits - 2)).shiftRight(bits + 2);
      }
      return t.getApprox(precision);
    }
  };

  /** Construct the sequence. */
  public A197009() {
    super(1, cosine(ANGLE.shiftRight(1)).inverse());
  }
}
