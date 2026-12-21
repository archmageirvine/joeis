package irvine.oeis.a344;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A344966 Decimal expansion of the sum of the reciprocals of the fourth powers of the zeros of the digamma function.
 * @author Gregory Morse
 */
public class A344966 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A344966() {
    super(2, CR.PI.pow(4).divide(9)
      .add(CR.GAMMA.square().multiply(2).multiply(CR.PI.square()).divide(3))
      .add(CR.GAMMA.multiply(4).multiply(Zeta.zeta(3)))
      .add(CR.GAMMA.pow(4)));
  }
}
