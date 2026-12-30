package irvine.oeis.a299;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A299630 Decimal expansion of 2*W(3/2), where W is the Lambert W function (or PowerLog); see Comments.
 * @author Gregory Morse
 */
public class A299630 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A299630() {
    super(1, LambertW.principal(CR.THREE.divide(2)).multiply(2));
  }
}
