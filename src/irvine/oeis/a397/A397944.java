package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397944 Decimal expansion of Sum_{k&gt;=1} H(k)*H(k,2)/(2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A397944 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397944() {
    super(0, Zeta.zeta(2).multiply(7).multiply(Zeta.zeta(3)).divide(4)
      .subtract(Zeta.zeta(5).multiply(589).divide(32))
      .add(CR.LOG2.multiply(121).multiply(Zeta.zeta(4)).divide(8))
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)))
      .add(CR.LOG2.pow(3).multiply(4).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.pow(5).multiply(2).divide(15))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(16)));
  }
}
