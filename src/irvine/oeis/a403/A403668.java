package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403668 Decimal expansion of 1/8 + A403667/4.
 * @author Gregory Morse
 */
public class A403668 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403668() {
    super(0, Zeta.zeta(3).multiply(21).divide(4).subtract(CR.valueOf(983).divide(162)).divide(CR.PI.pow(4)).add(CR.ONE.divide(8)));
  }
}
