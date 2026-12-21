package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398409 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k/2) / k^3, where H(x) is the harmonic number for the real value x.
 * @author Gregory Morse
 */
public class A398409 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398409() {
    super(0, Zeta.zeta(4).multiply(39).divide(16)
      .subtract(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(4))
      .add(CR.LOG2.square().multiply(Zeta.zeta(2)).divide(2))
      .subtract(CR.LOG2.pow(4).divide(12))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2)));
  }
}
