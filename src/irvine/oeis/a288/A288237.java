package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288237 Coefficients in the expansion of 1/([r]-[2*r]*x+[3*r]*x^2-...); [ ]=floor, r=sqrt(11/4).
 * @author Gregory Morse
 */
public class A288237 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288237() {
    super(null, CR.valueOf(11).divide(4).sqrt(), true);
  }
}
