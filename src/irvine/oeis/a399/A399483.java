package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399483 Decimal expansion of Sum_{k&gt;=1} (-1)^k * H(k) * O(k-1) / k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A399483 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399483() {
    super(0, CR.PI.multiply(new A006752().getCR()).divide(2)
      .subtract(Zeta.zeta(3).multiply(7).divide(16))
      .subtract(CR.PI.square().multiply(CR.LOG2).divide(16)));
  }
}
