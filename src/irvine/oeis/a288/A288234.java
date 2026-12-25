package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288234 Coefficients in the expansion of 1/([r]-[2*r]*x+[3*r]*x^2-...); [ ]=floor, r=-1+sqrt(7).
 * @author Gregory Morse
 */
public class A288234 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288234() {
    super(null, CR.SEVEN.sqrt().subtract(1), true);
  }
}
