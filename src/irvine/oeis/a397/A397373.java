package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397373 Decimal expansion of Sum_{k&gt;=1} (zeta(2) - H(k,2))*H(2*k)/k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A397373 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397373() {
    super(1, Zeta.zeta(4).multiply(15).divide(2)
      .subtract(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .add(CR.LOG2.square().multiply(2).multiply(Zeta.zeta(2)))
      .subtract(CR.LOG2.pow(4).divide(3))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(8)));
  }
}
