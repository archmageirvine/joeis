package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398592 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k,2) / k^2, where H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398592 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398592() {
    super(1, new A006752().getCR().square().multiply(2)
      .subtract(Zeta.zeta(4).multiply(353).divide(64))
      .add(CR.LOG2.multiply(35).multiply(Zeta.zeta(3)).divide(8))
      .subtract(CR.LOG2.square().multiply(5).multiply(Zeta.zeta(2)).divide(4))
      .add(CR.LOG2.pow(4).multiply(5).divide(24))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5)));
  }
}
