package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398411 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k) * H(k/2) / k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(x) is the harmonic number for the real value x.
 * @author Gregory Morse
 */
public class A398411 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398411() {
    super(0, Zeta.zeta(4).multiply(21).divide(4)
      .subtract(CR.LOG2.multiply(35).multiply(Zeta.zeta(3)).divide(8))
      .add(CR.LOG2.square().multiply(5).multiply(Zeta.zeta(2)).divide(4))
      .subtract(CR.LOG2.pow(4).multiply(5).divide(24))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5)));
  }
}
