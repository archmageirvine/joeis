package irvine.oeis.a102;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A102215 Expansion of Pi^2/50 in golden base (i.e., in irrational base phi = (1 + sqrt(5))/2).
 * @author Gregory Morse
 */
public class A102215 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A102215() {
    super(1, CR.PI.square().divide(50), CR.PHI, -1);
  }
}
