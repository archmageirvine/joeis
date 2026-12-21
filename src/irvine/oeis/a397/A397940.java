package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397940 Decimal expansion of Sum_{k&gt;=1} H(k)*H(2*k)/k^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397940 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397940() {
    super(1, Zeta.zeta(5).multiply(307).divide(16)
      .subtract(Zeta.zeta(2).multiply(Zeta.zeta(3)).divide(2))
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)))
      .add(CR.LOG2.pow(3).multiply(8).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.pow(5).multiply(8).divide(15))
      .subtract(CR.LOG2.multiply(16).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(16)));
  }
}
