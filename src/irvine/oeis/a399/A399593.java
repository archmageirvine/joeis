package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399593 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k)/(k+1)^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A399593 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399593() {
    super(0, CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2)
      .subtract(Zeta.zeta(4).multiply(15).divide(8))
      .add(Zeta.zeta(3).multiply(7).multiply(CR.LOG2).divide(4))
      .subtract(Zeta.zeta(2).multiply(CR.LOG2.square()).divide(2))
      .add(CR.LOG2.pow(4).divide(12)));
  }
}
