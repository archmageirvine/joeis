package irvine.oeis.a273;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A273842 Decimal expansion of the double integral int_{0..inf} int_{0..inf} 1/sqrt((1+x^2)(1+y^2)(1+(x+y)^2)) dx dy.
 * @author Gregory Morse
 */
public class A273842 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A273842() {
    super(1, CrFunctions.GAMMA.cr(CR.ONE_THIRD).pow(6).divide(CR.TWO.pow(CR.TWO.divide(3)).multiply(8).multiply(CR.PI.square())));
  }
}
