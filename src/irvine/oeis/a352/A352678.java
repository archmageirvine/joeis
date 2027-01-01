package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A352678 Expansion of sqrt(2) in base phi where phi = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A352678 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A352678() {
    super(1, CR.TWO.sqrt(), CR.PHI, 0);
  }
}
