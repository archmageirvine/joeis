package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288235 Coefficients in the expansion of 1/([r]-[2*r]*x+[3*r]*x^2-...); [ ]=floor, r=sqrt(e).
 * @author Gregory Morse
 */
public class A288235 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288235() {
    super(null, CR.E.sqrt(), true);
  }
}
