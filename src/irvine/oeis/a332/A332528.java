package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332528 Decimal expansion of the maximal curvature of the secant function.
 * @author Gregory Morse
 */
public class A332528 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332528() {
    super(1, curvature());
  }

  private static CR curvature() {
    // Set w = tan(x)^2 and differentiate the squared curvature.
    final CR w = new ZPolynomialFunction(Polynomial.create(-2, 4, 13, 6)).inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ZERO);
    final CR d = w.multiply(w.add(1)).add(1);
    return w.add(1).sqrt().multiply(w.multiply(2).add(1)).divide(d.multiply(d.sqrt()));
  }
}
