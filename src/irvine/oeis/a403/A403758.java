package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403758 Decimal expansion of the probability that the conic through five points chosen independently and uniformly at random in the unit square is an ellipse.
 * @author Gregory Morse
 */
public class A403758 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403758() {
    super(0, CR.PI.square().multiply(2800)
      .add(CR.LOG2.multiply(458240))
      .subtract(Zeta.zeta(3).multiply(84000))
      .subtract(242521).divide(6300));
  }
}
