package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398461 Decimal expansion of Sum_{k&gt;=1} AH(k) * H(k,2) / k^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number, and H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398461 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398461() {
    super(1, Zeta.zeta(5).multiply(27).divide(4)
      .add(Zeta.zeta(2).multiply(Zeta.zeta(3)).divide(2))
      .add(CR.LOG2.pow(3).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.multiply(23).multiply(Zeta.zeta(4)).divide(16))
      .subtract(CR.LOG2.pow(5).divide(10))
      .subtract(CR.LOG2.multiply(4).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(8)));
  }
}
