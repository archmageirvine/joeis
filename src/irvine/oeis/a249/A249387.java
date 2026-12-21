package irvine.oeis.a249;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A249387 Decimal expansion of the constant 'b' appearing in the asymptotic expression of the number of plane partitions of n as a*n^(-25/36)*exp(b*n^(2/3)).
 * @author Gregory Morse
 */
public class A249387 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A249387() {
    super(1, Zeta.zeta(3).pow(CR.ONE_THIRD).multiply(3).divide(CR.TWO.pow(CR.TWO.divide(3))));
  }
}
