package irvine.oeis.a284;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A284868 Decimal expansion of the derivative Ai'(0) (negated), where Ai is the Airy function of the first kind.
 * @author Gregory Morse
 */
public class A284868 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A284868() {
    super(0, CR.THREE.pow(CR.NEG_ONE.divide(3)).divide(CrFunctions.GAMMA.cr(CR.ONE_THIRD)));
  }
}
