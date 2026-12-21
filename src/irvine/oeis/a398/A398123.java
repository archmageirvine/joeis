package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398123 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k)/k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398123 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398123() {
    super(1, CR.PI.multiply(new A006752().getCR()).subtract(Zeta.zeta(3).multiply(23).divide(16)));
  }
}
