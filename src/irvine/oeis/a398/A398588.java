package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398588 Decimal expansion of Re(Li_4((1 + i))/2), where Li_4(z) is the polylogarithm function of order 4, and i is the imaginary unit.
 * @author Gregory Morse
 */
public class A398588 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398588() {
    super(0, Zeta.zeta(4).multiply(343).divide(1024)
      .subtract(CR.LOG2.square().multiply(5).multiply(Zeta.zeta(2)).divide(128))
      .add(CR.LOG2.pow(4).divide(96))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5).divide(16)));
  }
}
