package irvine.oeis.a174;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A174609 Decimal expansion 2+(1/log(Phi))*sum(k&gt;=3,log(((2^k-1)*Phi^2+2*Phi)/((2^k-1)*Phi^2-2)))=3.1152... where Phi=(1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A174609 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A174609() {
    super(1, RapidRealSum.sum(3, false, k -> CR.PHI.multiply(2).add(2)
      .divide(CR.PHI.square().multiply(Z.ONE.shiftLeft(k).subtract(1)).subtract(2)).add(1).log().divide(4))
      .multiply(4).divide(CR.PHI.log()).add(2));
  }
}
