package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332527 Decimal expansion of the maximal curvature of the tangent function.
 * @author Gregory Morse
 */
public class A332527 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332527() {
    super(0, curvature());
  }

  private static CR curvature() {
    // Set w = tan(x)^2 and differentiate the squared curvature.
    final CR w = new ZPolynomialFunction(Polynomial.create(-2, -2, 5, 3)).inverseMonotone(CR.HALF, CR.ONE).execute(CR.ZERO);
    final CR d = w.add(1).square().add(1);
    return w.sqrt().multiply(2).multiply(w.add(1)).divide(d.multiply(d.sqrt()));
  }
}
