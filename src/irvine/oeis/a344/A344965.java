package irvine.oeis.a344;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A344965 Decimal expansion of the sum of the reciprocals of the cubes of the zeros of the digamma function (negated).
 * @author Gregory Morse
 */
public class A344965 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A344965() {
    super(1, CR.GAMMA.multiply(CR.PI.square()).divide(2).add(Zeta.zeta(3).multiply(4)).add(CR.GAMMA.pow(3)));
  }
}
