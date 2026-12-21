package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397295 Decimal expansion of Sum_{k&gt;=1} H(k)*H(2*k)/(2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397295 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397295() {
    super(1, CR.LOG2.pow(4).divide(12)
      .subtract(CR.LOG2.square().multiply(Zeta.zeta(2)).divide(2))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(8))
      .subtract(Zeta.zeta(4).divide(4))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2)));
  }
}
