package irvine.oeis.a202;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A202108 Expansion of 4/sqrt(phi) in base phi, where phi=(1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A202108 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A202108() {
    super(2, CR.FOUR.divide(CR.PHI.sqrt()), CR.PHI, 2);
  }
}
