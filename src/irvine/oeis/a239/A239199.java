package irvine.oeis.a239;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A239199 Expansion of Pi in the irrational base b=sqrt(3).
 * @author Gregory Morse
 */
public class A239199 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A239199() {
    super(-2, CR.PI, CR.THREE.sqrt(), 2);
  }
}
