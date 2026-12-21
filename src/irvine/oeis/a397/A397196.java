package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397196 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(2*k,2)/k, where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A397196 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397196() {
    super(0, Zeta.zeta(3).multiply(2)
      .subtract(CR.LOG2.multiply(Zeta.zeta(2)).divide(8))
      .subtract(CR.PI.multiply(new A006752().getCR()).divide(2)));
  }
}
