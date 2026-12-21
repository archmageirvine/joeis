package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397920 Decimal expansion of Sum_{k&gt;=1} binomial(2*k,k)*(zeta(2)-H(k,2))/(k^3*4^k), where H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A397920 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397920() {
    super(0, CR.LOG2.pow(5).multiply(8).divide(15)
      .subtract(CR.LOG2.pow(3).multiply(4).multiply(Zeta.zeta(2)).divide(3))
      .add(CR.LOG2.square().multiply(4).multiply(Zeta.zeta(3)))
      .add(CR.LOG2.multiply(Zeta.zeta(4)))
      .subtract(Zeta.zeta(5).multiply(123).divide(8))
      .add(CR.LOG2.multiply(16).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(16)));
  }
}
