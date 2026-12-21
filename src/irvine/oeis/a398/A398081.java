package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398081 Decimal expansion of Sum_{k&gt;=1} (zeta(3) - H(k,3)) * H(2*k)/(2*k+1), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,3) = A007408(k)/A007409(k) is the k-th harmonic number of order 3.
 * @author Gregory Morse
 */
public class A398081 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398081() {
    super(0, CR.LOG2.pow(3).multiply(2).multiply(Zeta.zeta(2)).divide(3)
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .add(CR.LOG2.multiply(53).multiply(Zeta.zeta(4)).divide(8))
      .subtract(CR.LOG2.pow(5).divide(15))
      .subtract(Zeta.zeta(5).multiply(31).divide(16))
      .subtract(Zeta.zeta(2).multiply(21).multiply(Zeta.zeta(3)).divide(8))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(8)));
  }
}
