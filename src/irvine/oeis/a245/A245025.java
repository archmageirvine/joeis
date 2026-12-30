package irvine.oeis.a245;

import irvine.math.cr.CR;
import irvine.oeis.a244.A244996;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245025 Decimal expansion of the moment derivative W_3'(2) associated with the radial probability distribution of a 3-step uniform random walk.
 * @author Gregory Morse
 */
public class A245025 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A245025() {
    super(1, CR.TWO.add(new A244996().getCR().multiply(3)).subtract(CR.THREE.sqrt().multiply(3).divide(CR.PI.multiply(2))));
  }
}
