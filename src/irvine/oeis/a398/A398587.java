package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398587 Decimal expansion of Re(Li_4(1 + i)), where Li_4(z) is the polylogarithm function of order 4, and i is the imaginary unit.
 * @author Gregory Morse
 */
public class A398587 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398587() {
    super(0, Zeta.zeta(4).multiply(485).divide(512)
      .add(CR.LOG2.square().multiply(Zeta.zeta(2)).divide(8))
      .subtract(CR.LOG2.pow(4).multiply(5).divide(384))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5).divide(16)));
  }
}
