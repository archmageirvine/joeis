package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398591 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k) / k^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398591 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398591() {
    super(1, Zeta.zeta(4).multiply(195).divide(32)
      .subtract(CR.LOG2.multiply(35).multiply(Zeta.zeta(3)).divide(8))
      .add(CR.LOG2.square().multiply(5).multiply(Zeta.zeta(2)).divide(4))
      .subtract(CR.LOG2.pow(4).multiply(5).divide(24))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5)));
  }
}
