package irvine.oeis.a099;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A099288 Decimal expansion of the imaginary error function at 1.
 * @author Gregory Morse
 */
public class A099288 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A099288() {
    super(1, CR.TWO.divide(CR.PI.sqrt())
      .multiply(ComputableReals.SINGLETON.hypergeometric(CR.HALF, CR.THREE.divide(2), CR.ONE)));
  }
}
