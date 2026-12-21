package irvine.oeis.a144;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A144665 Decimal expansion of product_{n=2..infinity} (n^6-1)/(n^6+1).
 * @author Gregory Morse
 */
public class A144665 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A144665() {
    super(0, CR.PI.multiply(CR.THREE.sqrt().multiply(CR.PI).cosh()
        .add(1)).divide(CR.PI.sinh()).divide(CR.PI.cosh()
        .subtract(CR.THREE.sqrt().multiply(CR.PI).cos())).divide(3));
  }
}
