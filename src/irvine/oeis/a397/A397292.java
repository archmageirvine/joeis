package irvine.oeis.a397;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A397292 Decimal expansion of Sum_{k&gt;=1} H(k)*H(2*k)/k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397292 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A397292() {
    super(1, Zeta.zeta(4).multiply(13).divide(8)
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .subtract(CR.LOG2.square().multiply(Zeta.zeta(2)))
      .add(CR.LOG2.pow(4).divide(6))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(4)));
  }
}
