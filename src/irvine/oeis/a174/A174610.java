package irvine.oeis.a174;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A174610 Decimal expansion (1/log(Phi))*sum(k&gt;=1,log((2^k*Phi^2+Phi)/(2^k*Phi^2-1)))=2.02197... where Phi=(1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A174610 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A174610() {
    super(1, RapidRealSum.sum(1, false, k -> CR.PHI.square()
      .divide(CR.PHI.square().shiftLeft(k).subtract(1)).add(1).log()).divide(CR.PHI.log()));
  }
}
