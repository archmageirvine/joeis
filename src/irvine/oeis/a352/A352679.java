package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A352679 Expansion of sqrt(3) in base phi where phi = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A352679 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A352679() {
    super(2, CR.THREE.sqrt(), CR.PHI, 1);
  }
}
