package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396741 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(k)^2/k^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A396741 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396741() {
    super(0, CR.LOG2.pow(5).multiply(2).divide(15)
      .subtract(Zeta.zeta(2).multiply(11).multiply(Zeta.zeta(3)).divide(8))
      .subtract(Zeta.zeta(5).multiply(19).divide(32))
      .add(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(4))
      .subtract(CR.LOG2.pow(3).multiply(2).multiply(Zeta.zeta(2)).divide(3))
      .add(CR.LOG2.multiply(4).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(4)));
  }
}
