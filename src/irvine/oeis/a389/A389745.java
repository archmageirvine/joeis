package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A389745 Decimal expansion of Sum_{k&gt;=1} (zeta(2*k+1)-1) / (2^(2*k) * (2*k+1)).
 * @author Gregory Morse
 */
public class A389745 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A389745() {
    super(0, CR.ONE.subtract(CR.GAMMA).subtract(CR.THREE.divide(2).log()));
  }
}
