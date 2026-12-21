package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396736 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(k,2)/k^2, where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A396736 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396736() {
    super(0, CR.LOG2.pow(4).divide(6)
      .subtract(CR.LOG2.square().multiply(Zeta.zeta(2)))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .subtract(Zeta.zeta(4).multiply(51).divide(16))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(4)));
  }
}
