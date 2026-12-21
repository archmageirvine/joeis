package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A386711 Decimal expansion of Sum_{k&gt;=2} (zeta(k)-1)/(k+1).
 * @author Gregory Morse
 */
public class A386711 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A386711() {
    super(0, CR.THREE.divide(2).subtract(CR.GAMMA.divide(2)).subtract(CR.PI.multiply(2).log().divide(2)));
  }
}
