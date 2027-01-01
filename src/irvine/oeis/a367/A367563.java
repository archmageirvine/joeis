package irvine.oeis.a367;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A367563 Decimal expansion of Erfi(1/2), where Erfi is the imaginary error function.
 * @author Gregory Morse
 */
public class A367563 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A367563() {
    super(0, CR.ONE.divide(CR.PI.sqrt())
      .multiply(ComputableReals.SINGLETON.hypergeometric(CR.HALF, CR.THREE.divide(2), CR.ONE.divide(4))));
  }
}
