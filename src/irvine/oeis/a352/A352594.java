package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A352594 Expansion of square root of the golden ratio phi in base phi.
 * @author Gregory Morse
 */
public class A352594 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A352594() {
    super(1, CR.PHI.sqrt(), CR.PHI, 0);
  }
}
