package irvine.oeis.a105;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A105165 Expansion of e in base phi.
 * @author Gregory Morse
 */
public class A105165 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A105165() {
    super(3, CR.E, CR.PHI, 2);
  }
}
