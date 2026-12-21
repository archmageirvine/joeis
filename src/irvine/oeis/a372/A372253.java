package irvine.oeis.a372;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A372253 Decimal expansion of Sum_{k&gt;=0} (1 / (k^2 + k + 1)).
 * @author Gregory Morse
 */
public class A372253 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A372253() {
    super(1, CR.PI.divide(CR.THREE.sqrt()).multiply(CR.PI.multiply(CR.THREE.sqrt()).divide(2).tanh()));
  }
}
