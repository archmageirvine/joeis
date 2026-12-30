package irvine.oeis.a129;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A129407 Balanced ternary expansion of L(3, chi3), where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A129407 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A129407() {
    super(0, new DecimalExpansionSequence(1, new A129404().getCR().add(CR.THREE.divide(2)), 3), t -> t.subtract(1));
  }
}
