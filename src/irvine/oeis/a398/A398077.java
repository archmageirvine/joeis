package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398077 Decimal expansion of Sum_{k&gt;=1} (zeta(3) - H(k,3)) * H(2*k)/k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,3) = A007408(k)/A007409(k) is the k-th harmonic number of order 3.
 * @author Gregory Morse
 */
public class A398077 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398077() {
    super(0, Zeta.zeta(5).multiply(203).divide(8)
      .add(Zeta.zeta(2).multiply(11).multiply(Zeta.zeta(3)).divide(4))
      .subtract(CR.LOG2.multiply(53).multiply(Zeta.zeta(4)).divide(4))
      .add(CR.LOG2.pow(3).multiply(4).multiply(Zeta.zeta(2)).divide(3))
      .subtract(CR.LOG2.pow(5).multiply(2).divide(5))
      .subtract(CR.LOG2.multiply(16).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(32)));
  }
}
