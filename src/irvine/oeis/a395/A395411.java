package irvine.oeis.a395;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A395411 Decimal expansion of Sum_{k&gt;=2} (zeta(k)-1)*k^2/(k+1).
 * @author Gregory Morse
 */
public class A395411 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A395411() {
    super(1, CR.THREE.divide(2).subtract(CR.GAMMA.divide(2)).add(Zeta.zeta(2)).subtract(CR.PI.multiply(2).log().divide(2)));
  }
}
