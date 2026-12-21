package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A377644 Decimal expansion of Li_3(2 - phi).
 * @author Gregory Morse
 */
public class A377644 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A377644() {
    super(0, CR.TWO.divide(3).multiply(CR.PHI.log().pow(3))
      .subtract(CR.PI.square().multiply(2).divide(15).multiply(CR.PHI.log()))
      .add(Zeta.zeta(3).multiply(4).divide(5)));
  }
}
