package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398079 Decimal expansion of Sum_{k&gt;=1} (zeta(3) - H(k,3)) * H(k)/(2*k+1), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,3) = A007408(k)/A007409(k) is the k-th harmonic number of order 3.
 * @author Gregory Morse
 */
public class A398079 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398079() {
    super(0, Zeta.zeta(2).multiply(7).multiply(Zeta.zeta(3)).divide(4)
      .subtract(Zeta.zeta(5).multiply(279).divide(16))
      .add(CR.LOG2.pow(3).multiply(4).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)))
      .add(CR.LOG2.multiply(53).multiply(Zeta.zeta(4)).divide(4))
      .subtract(CR.LOG2.pow(5).multiply(2).divide(15))
      .add(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(16)));
  }
}
