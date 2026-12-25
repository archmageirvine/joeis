package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288232 Coefficients in the expansion of 1/([r]-[2*r]*x+[3*r]*x^2-...); []=floor, r=3*e/5.
 * @author Gregory Morse
 */
public class A288232 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288232() {
    super(null, CR.E.multiply(3).divide(5), true);
  }
}
