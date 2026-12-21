package irvine.oeis.a248;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A248914 Decimal expansion of L = Integral_{t=0..1} 1/(1-2t^2/3) dt, an auxiliary constant associated with one of the integral inequalities studied by David Boyd.
 * @author Gregory Morse
 */
public class A248914 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A248914() {
    super(1, CR.THREE.divide(2).sqrt().multiply(ComputableReals.SINGLETON.atanh(CR.TWO.divide(3).sqrt())));
  }
}
