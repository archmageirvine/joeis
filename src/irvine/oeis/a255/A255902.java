package irvine.oeis.a255;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A255902 Decimal expansion of the limit as n tends to infinity of n*s_n, where the s_n are the hexagonal circle-packing rigidity constants.
 * @author Gregory Morse
 */
public class A255902 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A255902() {
    super(1, CR.TWO.pow(CR.FOUR.divide(3)).divide(3).multiply(CrFunctions.GAMMA.cr(CR.ONE_THIRD).square()).divide(CrFunctions.GAMMA.cr(CR.TWO.divide(3))));
  }
}
