package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397946 Decimal expansion of Sum_{k&gt;=1} H(k)*H(2*k)/(2*k+1)^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397946 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397946() {
    super(0, CR.LOG2.pow(5).divide(12)
      .subtract(CR.LOG2.pow(3).multiply(Zeta.zeta(2)).divide(2))
      .add(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(4))
      .subtract(CR.LOG2.multiply(17).multiply(Zeta.zeta(4)).divide(8))
      .add(Zeta.zeta(5).multiply(31).divide(128))
      .add(CR.LOG2.multiply(2).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF))));
  }
}
