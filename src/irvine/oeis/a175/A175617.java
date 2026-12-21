package irvine.oeis.a175;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A175617 Decimal expansion of product_{n&gt;=2} (1-n^(-6)).
 * @author Gregory Morse
 */
public class A175617 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A175617() {
    super(0, CR.ONE.add(CR.THREE.sqrt().multiply(CR.PI).cosh()).divide(CR.PI.square().multiply(12)));
  }
}
