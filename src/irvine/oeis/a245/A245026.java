package irvine.oeis.a245;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245026 Decimal expansion of the moment derivative W_4'(2) associated with the radial probability distribution of a 4-step uniform random walk.
 * @author Gregory Morse
 */
public class A245026 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A245026() {
    super(1, CR.THREE.add(Zeta.zeta(3).multiply(14).subtract(12).divide(CR.PI.square())));
  }
}
