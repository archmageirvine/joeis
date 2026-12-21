package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398462 Decimal expansion of Sum_{k&gt;=1} AH(k) * AH(k,2) / k^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number, and AH(k,2) = A119682(k)/A334580(k) is the k-th alternating harmonic (or skew-harmonic) number of order 2.
 * @author Gregory Morse
 */
public class A398462 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398462() {
    super(1, CR.LOG2.pow(3).multiply(Zeta.zeta(2)).divide(3)
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(4))
      .add(CR.LOG2.multiply(49).multiply(Zeta.zeta(4)).divide(8))
      .subtract(Zeta.zeta(5).multiply(23).divide(8))
      .subtract(Zeta.zeta(2).multiply(3).multiply(Zeta.zeta(3)).divide(4))
      .subtract(CR.LOG2.pow(5).divide(30))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(4)));
  }
}
