package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397293 Decimal expansion of Sum_{k&gt;=1} H(k,2)/(2*k+1)^2, where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A397293 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397293() {
    super(0, CR.LOG2.pow(4).divide(3)
      .subtract(CR.LOG2.square().multiply(2).multiply(Zeta.zeta(2)))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)))
      .subtract(Zeta.zeta(4).multiply(121).divide(16))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(8)));
  }
}
