package irvine.oeis.a245;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245287 Decimal expansion of the Landau-Kolmogorov constant C(4,2) for derivatives in L_2(0, infinity).
 * @author Gregory Morse
 */
public class A245287 extends DecimalExpansionSequence {

  private static CR value() {
    final CR x = new ZPolynomialFunction(Polynomial.create(1, -4, -2, 0, 1)).inverseMonotone(CR.valueOf(0.125), CR.valueOf(0.25)).execute(CR.ZERO);
    return CR.TWO.divide(x).sqrt();
  }

  /** Construct the sequence. */
  public A245287() {
    super(1, value());
  }
}
