package irvine.oeis.a214;

import irvine.math.cr.CR;
import irvine.oeis.a261.A261024;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A214552 Decimal expansion of the Dirichlet L-series of the non-principal character mod 6 evaluated at s=2.
 * @author Gregory Morse
 */
public class A214552 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A214552() {
    super(0, new A261024().getCR().multiply(5).divide(CR.THREE.sqrt().multiply(2)));
  }
}
