package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397377 Decimal expansion of Sum_{k&gt;=1} (zeta(2) - H(k,2))*H(2*k)/(2*k+1), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A397377 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397377() {
    super(1, CR.LOG2.pow(4).divide(4)
      .subtract(Zeta.zeta(4).multiply(57).divide(16))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .subtract(CR.LOG2.square().multiply(3).multiply(Zeta.zeta(2)).divide(2))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(6)));
  }
}
