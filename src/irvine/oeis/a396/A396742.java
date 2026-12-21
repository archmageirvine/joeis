package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396742 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(k)^3/k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A396742 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396742() {
    super(0, CR.LOG2.pow(5).divide(5)
      .subtract(CR.LOG2.pow(3).multiply(Zeta.zeta(2)))
      .add(CR.LOG2.square().multiply(21).multiply(Zeta.zeta(3)).divide(8))
      .subtract(Zeta.zeta(2).multiply(27).multiply(Zeta.zeta(3)).divide(16))
      .subtract(Zeta.zeta(5).multiply(9).divide(4))
      .add(CR.LOG2.multiply(6).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(6)));
  }
}
