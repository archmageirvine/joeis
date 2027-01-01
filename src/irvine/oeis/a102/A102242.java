package irvine.oeis.a102;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A102242 Expansion of Pi^2 in golden base (i.e., in irrational base phi = (1 + sqrt(5))/2).
 * @author Gregory Morse
 */
public class A102242 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A102242() {
    super(0, CR.PI.square(), CR.PHI, 4);
  }
}
