package irvine.oeis.a284;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A284867 Decimal expansion of Ai(0), where Ai is the Airy function of the first kind.
 * @author Gregory Morse
 */
public class A284867 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A284867() {
    super(0, CrFunctions.GAMMA.cr(CR.TWO.divide(3)).inverse().divide(CR.THREE.pow(CR.TWO.divide(3))));
  }
}
