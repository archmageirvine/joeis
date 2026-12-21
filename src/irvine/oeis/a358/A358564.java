package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A358564 Decimal expansion of Gi(0), where Gi is the inhomogeneous Airy function of the first kind (also called Scorer function).
 * @author Gregory Morse
 */
public class A358564 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A358564() {
    super(0, CR.THREE.pow(CR.SEVEN.divide(6)).multiply(CrFunctions.GAMMA.cr(CR.TWO.divide(3))).inverse());
  }
}
