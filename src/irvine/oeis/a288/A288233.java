package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288233 Coefficients in the expansion of 1/([r]-[2*r]*x+[3*r]*x^2-...); [ ]=floor, r=sqrt(8/3).
 * @author Gregory Morse
 */
public class A288233 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288233() {
    super(null, CR.EIGHT.divide(3).sqrt(), true);
  }
}
