package irvine.oeis.a242;

import irvine.math.cr.CR;
import irvine.math.cr.StieltjesGamma;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A242610 Decimal expansion of 1-gamma-gamma(1), a constant related to the asymptotic expansion of j(n), the counting function of "jagged" numbers, where gamma is Euler-Mascheroni constant and gamma(1) the first Stieltjes constant.
 * @author Gregory Morse
 */
public class A242610 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A242610() {
    super(0, CR.ONE.subtract(CR.GAMMA).subtract(new StieltjesGamma(1)));
  }
}
