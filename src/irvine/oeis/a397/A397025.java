package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397025 Decimal expansion of Sum_{k&gt;=0} binomial(2*k, k)^2 * (H(2*k) - H(k) - log(2))^2 / 16^k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397025 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397025() {
    super(0, new A006752().getCR().multiply(2).subtract(Zeta.zeta(3).multiply(7).divide(CR.PI.multiply(2))));
  }
}
