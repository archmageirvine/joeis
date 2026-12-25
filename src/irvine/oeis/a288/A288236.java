package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.gf.GroupedBeattyQuotient;

/**
 * A288236 Coefficients in the expansion of 1/([r]-[2*r]*x+[3*r]*x^2-...); [ ]=floor, r=-4/5+sqrt(6).
 * @author Gregory Morse
 */
public class A288236 extends GroupedBeattyQuotient {

  /** Construct the sequence. */
  public A288236() {
    super(null, CR.SIX.sqrt().subtract(CR.FOUR.divide(5)), true);
  }
}
