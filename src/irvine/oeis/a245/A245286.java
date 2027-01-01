package irvine.oeis.a245;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245286 Decimal expansion of the Landau-Kolmogorov constant C(4,1) for derivatives in L_2(0, infinity).
 * @author Gregory Morse
 */
public class A245286 extends DecimalExpansionSequence {

  private static CR value() {
    final CR x = new ZPolynomialFunction(Polynomial.create(1, 0, -8, 0, -6, 0, 0, 0, 1)).inverseMonotone(CR.valueOf(0.25), CR.valueOf(0.375)).execute(CR.ZERO);
    return CR.THREE.sqrt().sqrt().multiply(4).divide(3).divide(x).sqrt();
  }

  /** Construct the sequence. */
  public A245286() {
    super(1, value());
  }
}
