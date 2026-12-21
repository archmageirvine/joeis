package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398386 Decimal expansion of Sum_{k&gt;=1} binomial(2*k,k) * H(2*k,2) / (k * 4^k), where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398386 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398386() {
    super(1, CR.PI.multiply(2).multiply(new A006752().getCR()).subtract(Zeta.zeta(3).multiply(25).divide(8)));
  }
}
