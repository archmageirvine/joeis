package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398078 Decimal expansion of Sum_{k&gt;=1} (zeta(3) - H(2*k,3)) * H(2*k)/k, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,3) = A007408(k)/A007409(k) is the k-th harmonic number of order 3.
 * @author Gregory Morse
 */
public class A398078 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398078() {
    super(0, CR.LOG2.pow(3).multiply(Zeta.zeta(2)).divide(6)
      .add(CR.LOG2.square().multiply(7).multiply(Zeta.zeta(3)).divide(8))
      .subtract(CR.LOG2.multiply(49).multiply(Zeta.zeta(4)).divide(16))
      .add(Zeta.zeta(5).multiply(55).divide(32))
      .add(Zeta.zeta(2).multiply(23).multiply(Zeta.zeta(3)).divide(16))
      .subtract(CR.LOG2.pow(5).divide(20))
      .subtract(CR.LOG2.multiply(2).multiply(CrFunctions.POLYLOG.cr(4, CR.HALF)))
      .subtract(CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(4)));
  }
}
