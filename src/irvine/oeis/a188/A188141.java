package irvine.oeis.a188;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A188141 Decimal expansion of integral ((arctan(1/x))^3,x=0..infinity).
 * @author Gregory Morse
 */
public class A188141 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A188141() {
    super(1, CR.THREE.divide(8).multiply(CR.PI.square().multiply(CR.FOUR.log()).subtract(Zeta.zeta(3).multiply(7))));
  }
}
