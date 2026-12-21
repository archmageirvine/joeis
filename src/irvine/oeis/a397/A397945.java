package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397945 Decimal expansion of Sum_{k&gt;=1} H(k)^3/(2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397945 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397945() {
    super(1, Zeta.zeta(2).multiply(7).multiply(Zeta.zeta(3)).divide(4)
      .subtract(Zeta.zeta(5).multiply(1271).divide(32))
      .add(CR.LOG2.multiply(183).multiply(Zeta.zeta(4)).divide(8))
      .subtract(CR.LOG2.pow(3).multiply(2).multiply(Zeta.zeta(2)))
      .subtract(CR.LOG2.pow(5).multiply(2).divide(5))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(48)));
  }
}
