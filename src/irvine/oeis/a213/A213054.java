package irvine.oeis.a213;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A213054 Decimal expansion of first Chandrasekhar's nearest neighbor constant.
 * @author Gregory Morse
 */
public class A213054 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A213054() {
    super(0, CrFunctions.GAMMA.cr(CR.FOUR.divide(3)).divide(CR.PI.multiply(4).divide(3).pow(CR.ONE_THIRD)));
  }
}
