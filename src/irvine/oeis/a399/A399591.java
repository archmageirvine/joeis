package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399591 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * O(k-1)/(k+1)^2, where O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A399591 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399591() {
    super(0, Zeta.zeta(3).multiply(7).divide(4)
      .subtract(Zeta.zeta(2).divide(2))
      .add(CR.PI.multiply(CR.ONE
          .subtract(new A006752().getCR())))
      .subtract(CR.LOG2.multiply(2)));
  }
}
