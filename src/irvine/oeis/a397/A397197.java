package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397197 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(2*k,3)/k, where H(k,3) = A007408(k)/A007409(k) is the k-th harmonic number of order 3.
 * @author Gregory Morse
 */
public class A397197 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397197() {
    super(0, Zeta.zeta(4).multiply(199).divide(128)
      .subtract(new A006752().getCR().square())
      .subtract(CR.LOG2.multiply(3).multiply(Zeta.zeta(3)).divide(32)));
  }
}
