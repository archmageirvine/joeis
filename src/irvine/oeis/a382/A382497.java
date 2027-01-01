package irvine.oeis.a382;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A382497 Decimal expansion of 3*log(x0)/(log(8*x0/3) - 8 + Pi/sqrt(3)), where x0 is the unique real root of 96*x^3 - 786663*x^2 + 17288*x - 96 = 0.
 * @author Gregory Morse
 */
public class A382497 extends DecimalExpansionSequence {

  private static final UnaryCrFunction LOG = new UnaryCrFunction() {
    @Override
    public CR execute(final CR x) {
      // Argument reduction shortens the power series at high precision.
      CR y = x.shiftRight(80).exp();
      for (int k = 0; k < 80; ++k) {
        y = y.square();
      }
      return y;
    }
  }.inverseMonotone(CR.NINE, CR.TEN);

  private static CR value() {
    final CR x = new ZPolynomialFunction(Polynomial.create(-96, 17288, -786663, 96))
      .inverseMonotone(CR.valueOf(8194.375), CR.valueOf(8194.5)).execute(CR.ZERO);
    return LOG.execute(x).multiply(3).divide(LOG.execute(x.multiply(8).divide(3)).subtract(8).add(CR.PI.divide(CR.THREE.sqrt())));
  }

  /** Construct the sequence. */
  public A382497() {
    super(1, value());
  }
}
