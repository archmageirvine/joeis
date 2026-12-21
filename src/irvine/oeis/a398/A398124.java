package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398124 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k) * H(k, 2) / k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398124 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398124() {
    super(0, CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(8)
      .add(CR.LOG2.pow(4).divide(12))
      .subtract(Zeta.zeta(4))
      .subtract(CR.LOG2.square().multiply(Zeta.zeta(2)).divide(4))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2)));
  }
}
