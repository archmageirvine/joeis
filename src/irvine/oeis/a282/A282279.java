package irvine.oeis.a282;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A282279 Decimal expansion of minimal radius of a circle that contains 12 non-overlapping unit disks.
 * @author Gregory Morse
 */
public class A282279 extends DecimalExpansionSequence {

  private static CR value() {
    final CR x = new ZPolynomialFunction(Polynomial.create(9, -15, 7, 0, -3, 1)).inverseMonotone(CR.valueOf(2.5), CR.valueOf(2.625)).execute(CR.ZERO);
    return CR.ONE.add(x.multiply(2).divide(CR.THREE.sqrt()));
  }

  /** Construct the sequence. */
  public A282279() {
    super(1, value());
  }
}
