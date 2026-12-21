package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397294 Decimal expansion of Sum_{k&gt;=1} H(k)^2/(2*k+1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397294 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397294() {
    super(0, CR.LOG2.pow(4).divide(3)
      .add(CR.LOG2.square().multiply(Zeta.zeta(2)))
      .subtract(Zeta.zeta(4).multiply(61).divide(16))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(8)));
  }
}
