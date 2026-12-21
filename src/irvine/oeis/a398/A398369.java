package irvine.oeis.a398;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398369 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k) * AH(k) / k^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A398369 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398369() {
    super(0, Zeta.zeta(4).multiply(29).divide(16)
      .add(CR.LOG2.square().multiply(3).multiply(Zeta.zeta(2)).divide(4))
      .subtract(CR.LOG2.pow(4).divide(8))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(3)));
  }
}
